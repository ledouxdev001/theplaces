package com.hogo.places.srvc.controller.user.picture;

import com.google.common.io.Files;
import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.image.UploadImageResponse;
import com.hogo.places.srvc.controller.file.ValidFile;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageService;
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
@RequestMapping(path = "/v1/users/{userId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserImageController extends AbstractController {

   private UserImageService userImageService;
   private SessionComponent sessionComponent;

   public UserImageController(UserImageService userImageService, SessionComponent sessionComponent) {
      this.userImageService = userImageService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping("/")
   public ResponseEntity<UploadImageResponse> upload(@Validated @ValidFile @RequestParam("file") MultipartFile multipartFile,
                                                     @RequestParam("clientId") String clientId) {
      String userId = sessionComponent.getUser();
      if(userId != null) {
         Long _userId = Long.parseLong(userId);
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

            UserImageBean userImageBean = userImageService.create(_userId, clientId, fileDescriptor);
            String filename = userImageBean.getId() + "." + extension;
            userImageService.store(_userId, descriptorInputStream, filename);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(UploadImageResponse.builder()
                            .id(userImageBean.getId())
                            .image(buildProfileImage(_userId, userImageBean.getId()))
                            .build());
         } catch (IOException e) {
            throw new ImageServiceException(e);
         }
      }
      return null;
   }

   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable(name = "userId") Long userId,
                                                    @PathVariable Long imageId) throws IOException {

         Optional<UserImageBean> optionalImage = userImageService.findUserIdAndIdProfilePicture(userId, imageId);
         if(optionalImage.isEmpty()) {
            throw new ResourceNotFound("Image (" + imageId + ") not found for user (" + userId + ")");
         }
         UserImageBean userImageBean = optionalImage.get();
         String filename = userImageBean.getId() + "." + userImageBean.getExtension();

         ImageResource imageResource = userImageService.get(userId, filename, userImageBean.getMimeType());

         Resource resource = imageResource.getResource();
         StreamingResponseBody responseBody = outputStream -> Files.copy(resource.getFile(), outputStream);

         return ResponseEntity.ok()
                 .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageResource.getFilename() + "\"")
                 .contentType(MediaType.valueOf(imageResource.getContentType()))
                 .contentLength(resource.contentLength())
                 .body(responseBody);
   }

   @DeleteMapping(path = "/{imageId}/")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(name = "imageId") Long imageId) {
      String userId = sessionComponent.getUser();
      if(userId != null) {
         userImageService.delete(Long.parseLong(userId), imageId);
      }
   }
}
