package com.hogo.places.srvc.controller.configuration.banner;

import com.google.common.io.Files;
import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.configuration.banner.BannerImageBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageService;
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
@RequestMapping(path = "/v1/banners/{bannerId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class BannerImageController extends AbstractController {
   private BannerImageService bannerImageService;

   public BannerImageController(BannerImageService bannerImageService) {
      this.bannerImageService = bannerImageService;
   }

   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable(name = "bannerId") Long bannerId,
                                                    @PathVariable(name = "imageId") Long imageId) throws IOException {

      Optional<BannerImageBean> optionalImage = bannerImageService.findByBannerIdAndId(bannerId, imageId);
      if(optionalImage.isEmpty()){
         throw new ResourceNotFound("BannerImageBean with id => (" + imageId + ") not found for bannerId ( "+bannerId+ ")");
      }

      BannerImageBean bannerImageBean = optionalImage.get();
      String filename = bannerImageBean.getId() + "." + bannerImageBean.getExtension();

      ImageResource imageResource = bannerImageService.get(bannerId, filename, bannerImageBean.getMimeType());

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
