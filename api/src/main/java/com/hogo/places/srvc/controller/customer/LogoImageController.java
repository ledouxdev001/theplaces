package com.hogo.places.srvc.controller.customer;

import com.google.common.io.Files;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.customer.CustomerService;
import com.hogo.places.srvc.core.customer.LogoImageBean;
import com.hogo.places.srvc.core.customer.LogoImageService;
import com.hogo.places.srvc.core.image.ImageResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;
import java.util.Optional;

@RestController
@Validated
@RequestMapping(path = "/v1/customers/{customerId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class LogoImageController {
   private LogoImageService logoImageService;
   private CustomerService customerService;

   public LogoImageController(LogoImageService logoImageService, CustomerService customerService) {
      this.logoImageService = logoImageService;
      this.customerService = customerService;
   }
   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable(name = "customerId") Long customerId,
                                                    @PathVariable(name = "imageId") Long imageId) throws IOException {

      Optional<LogoImageBean> optionalImage = logoImageService.findByCustomerIdAndId(customerId, imageId);
      if(optionalImage.isEmpty()) {
         throw new ResourceNotFound("Image (" + imageId + ") not found for listingId (" + customerId + ")");
      }
      LogoImageBean logoImageBean = optionalImage.get();
      String filename = logoImageBean.getId() + "." + logoImageBean.getExtension();

      ImageResource imageResource = logoImageService.get(customerId, filename, logoImageBean.getMimeType());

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
      ImageResource imageResource = logoImageService.getDefaultLogoImage();

      MediaType mediaType = MediaType.valueOf(imageResource.getContentType());
      Resource resource = imageResource.getResource();
      StreamingResponseBody responseBody = outputStream -> Files.copy(resource.getFile(), outputStream);
      return ResponseEntity.ok()
              .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageResource.getFilename() + "\"")
              .contentType(mediaType)
              .contentLength(resource.contentLength())
              .body(responseBody);
   }
}
