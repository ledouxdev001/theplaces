package com.hogo.places.srvc.controller.user.claim.proof;

import com.google.common.io.Files;
import com.hogo.places.srvc.controller.file.ValidFile;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofBean;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
@RequestMapping(path = "/v1/users/claims/{claimId}/files", produces = MediaType.APPLICATION_JSON_VALUE)
public class ClaimImageProofController {
   private ClaimImageProofService claimFileProofService;
   private ListingClaimService listingClaimService;
   private SessionComponent sessionComponent;

   public ClaimImageProofController(ClaimImageProofService claimFileProofService,
                                    ListingClaimService listingClaimService, SessionComponent sessionComponent) {
      this.claimFileProofService = claimFileProofService;
      this.listingClaimService = listingClaimService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping("/")
   public ResponseEntity<String> upload(@PathVariable Long claimId,
                                        @ValidFile
                                        @RequestParam("file") MultipartFile multipartFile,
                                        @RequestParam("clientId") String clientId) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(claimId, null);
      }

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

         ClaimImageProofBean claimFileProofBean = claimFileProofService.create(claimId, clientId, fileDescriptor);
         String filename = claimFileProofBean.getId() + "." + claimFileProofBean.getExtension();
         claimFileProofService.store(claimId, descriptorInputStream, filename);
         listingClaimService.createFile(claimId, buildFileClaimLink(claimId, claimFileProofBean.getId()));

         return ResponseEntity.status(HttpStatus.CREATED)
                 .body(buildFileClaimLink(claimId, claimFileProofBean.getId()));
      } catch (IOException e) {
         throw new ImageServiceException(e);
      }
   }

   @GetMapping("/{fileId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable("claimId") Long claimId,
                                                    @PathVariable("fileId") Long fileId) throws IOException {

      Optional<ClaimImageProofBean> optionalClaimProof = claimFileProofService.findByClaimIdAndFileId(claimId, fileId);
      if(optionalClaimProof.isEmpty()) {
         throw new ResourceNotFound("File (" + fileId + ") not found for claimId (" + claimId + ")");
      }
      ClaimImageProofBean claimFileProofBean = optionalClaimProof.get();
      String filename = claimFileProofBean.getId() + "." + claimFileProofBean.getExtension();

      ImageResource imageResource = claimFileProofService.get(claimId, filename, claimFileProofBean.getOriginalName(),
              claimFileProofBean.getMimeType());

      Resource resource = imageResource.getResource();
      StreamingResponseBody responseBody = outputStream -> Files.copy(resource.getFile(), outputStream);
      return ResponseEntity.ok()
              .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageResource.getFilename() + "\"")
              .contentType(MediaType.valueOf(imageResource.getContentType()))
              .contentLength(resource.contentLength())
              .body(responseBody);
   }

   private String buildFileClaimLink(Long claimId, Long fileId){
      return "/v1/users/claims/" + claimId + "/files/" + fileId;
   }
}
