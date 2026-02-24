package com.hogo.places.srvc.controller.system;

import com.google.common.io.Files;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.system.country.CityImageBean;
import com.hogo.places.srvc.core.system.country.CityImageService;
import com.hogo.places.srvc.core.system.country.CityService;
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
@RequestMapping(path = "/v1/cities/{cityId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class CityImageController {
   private CityImageService cityImageService;
   private CityService cityService;

   public CityImageController(CityImageService cityImageService, CityService cityService) {
      this.cityImageService = cityImageService;
      this.cityService = cityService;
   }

   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable(name = "cityId") Long cityId,
                                                    @PathVariable(name = "imageId") Long imageId) throws IOException {

      Optional<CityImageBean> optionalImage = cityImageService.findByCityIdAndId(cityId, imageId);
      if(optionalImage.isEmpty()) {
         throw new ResourceNotFound("Image (" + imageId + ") not found for listingId (" + cityId + ")");
      }
      CityImageBean cityImageBean = optionalImage.get();
      String filename = cityImageBean.getId() + "." + cityImageBean.getExtension();

      ImageResource imageResource = cityImageService.get(cityId, filename, cityImageBean.getMimeType());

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
      ImageResource imageResource = cityImageService.getDefaultCityImage();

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
