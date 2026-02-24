package com.hogo.places.srvc.controller.image;

import com.google.common.io.Files;
import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.file.ValidFile;
import com.hogo.places.srvc.controller.file.ValidImageHeightAndWidth;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

@RestController
@Validated
@RequestMapping(path = "/v1/listings/{listingId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListingImageController extends AbstractController {

   private ListingImageService listingImageService;
   private SessionComponent sessionComponent;

   public ListingImageController(ListingImageService listingImageService, SessionComponent sessionComponent) {
      this.listingImageService = listingImageService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping("/")
   public ResponseEntity<String> upload(@PathVariable Long listingId,
                                        @ValidFile @ValidImageHeightAndWidth
                                        @RequestParam("file") MultipartFile multipartFile,
                                        @RequestParam("clientId") String clientId) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      String contentType = multipartFile.getContentType();
      try {

         String originalFilename = multipartFile.getOriginalFilename();
         byte[] imageBytes = multipartFile.getBytes();

         String extension = Files.getFileExtension(originalFilename);

         InputStream descriptorInputStream = new BufferedInputStream(new ByteArrayInputStream(imageBytes));

         FileDescriptor fileDescriptor = new FileDescriptor();
         fileDescriptor.setExtension(extension);
         fileDescriptor.setOriginalFilename(originalFilename);
         fileDescriptor.setMimeType(contentType);

         ListingImageBean listingImageBean = listingImageService.create(listingId, clientId, fileDescriptor, ownerId);
         String filename = listingImageBean.getId() + "." + extension;
         listingImageService.store(listingId, descriptorInputStream, filename);

         return ResponseEntity.status(HttpStatus.CREATED)
                 .body(buildImage(listingId, listingImageBean.getId()));
      } catch (IOException e) {
         throw new ImageServiceException(e);
      }
   }

   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable Long listingId,
                                                    @PathVariable Long imageId) throws IOException {

      Optional<ListingImageBean> optionalImage = listingImageService.findByListingIdAndImageId(listingId, imageId);
      if(optionalImage.isEmpty()) {
         throw new ResourceNotFound("Image (" + imageId + ") not found for listingId (" + listingId + ")");
      }
      ListingImageBean listingImageBean = optionalImage.get();
      String filename = listingImageBean.getId() + "." + listingImageBean.getExtension();

      ImageResource imageResource = listingImageService.get(listingId, filename, listingImageBean.getOriginalName(),
              listingImageBean.getMimeType());

      Resource resource = imageResource.getResource();
      StreamingResponseBody responseBody = outputStream -> Files.copy(resource.getFile(), outputStream);
      return ResponseEntity.ok()
              .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageResource.getFilename() + "\"")
              .contentType(MediaType.valueOf(imageResource.getContentType()))
              .contentLength(resource.contentLength())
              .body(responseBody);
   }

   @GetMapping("/default")
   public ResponseEntity<StreamingResponseBody> get() throws IOException {
      ImageResource imageResource = listingImageService.getDefaultImage();

      MediaType mediaType = MediaType.valueOf(imageResource.getContentType());
      Resource resource = imageResource.getResource();
      StreamingResponseBody responseBody = outputStream -> Files.copy(resource.getFile(), outputStream);
      return ResponseEntity.ok()
              .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageResource.getFilename() + "\"")
              .contentType(mediaType)
              .contentLength(resource.contentLength())
              .body(responseBody);
   }

   @DeleteMapping(path = "/{imageId}/")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(name = "listingId") Long listingId,
                      @PathVariable(name = "imageId") Long imageId){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      listingImageService.delete(listingId, imageId);
   }

   @PutMapping(path ="/{imageId}/default")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingImageResponse setAsDefault(@PathVariable(value = "listingId") Long listingId,
                                                @PathVariable(name = "imageId") Long imageId){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }

      ListingImageBean listingImageBean = listingImageService.setAsDefault(listingId, imageId);
      return EditListingImageResponse.builder()
              .success(listingImageBean != null)
              .build();
   }
}
