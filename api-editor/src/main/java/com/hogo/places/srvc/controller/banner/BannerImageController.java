package com.hogo.places.srvc.controller.banner;

import com.google.common.io.Files;
import com.hogo.places.srvc.core.configuration.banner.BannerImageService;
import com.hogo.places.srvc.core.image.ImageResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;

@RestController
@RequestMapping(path = "/v1/banners/{bannerId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class BannerImageController {

   private BannerImageService bannerImageService;

   public BannerImageController(BannerImageService bannerImageService) {
      this.bannerImageService = bannerImageService;
   }

   @GetMapping("/default")
   public ResponseEntity<StreamingResponseBody> get() throws IOException {
      ImageResource imageResource = bannerImageService.getDefaultBannerImage();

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
