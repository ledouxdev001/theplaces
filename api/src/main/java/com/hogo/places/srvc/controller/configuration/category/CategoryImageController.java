package com.hogo.places.srvc.controller.configuration.category;

import com.google.common.io.Files;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageBean;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageService;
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
@RequestMapping(path = "/v1/categories/{categoryId}/images", produces = MediaType.APPLICATION_JSON_VALUE)
public class CategoryImageController {
   private CategoryImageService categoryImageService;

   public CategoryImageController(CategoryImageService categoryImageService) {
      this.categoryImageService = categoryImageService;
   }

   @GetMapping("/{imageId}")
   public ResponseEntity<StreamingResponseBody> get(@PathVariable(name = "categoryId") Long categoryId,
                                                    @PathVariable(name = "imageId") Long imageId) throws IOException {

      Optional<CategoryImageBean> optionalImage = categoryImageService.findCategoryImage(categoryId, imageId);
      if(optionalImage.isEmpty()){
         throw new ResourceNotFound("CategoryImageBean with id => (" + imageId + ") not found for categoryId ( "+categoryId+ ")");
      }

      CategoryImageBean categoryImageBean = optionalImage.get();
      String filename = categoryImageBean.getId() + "." + categoryImageBean.getExtension();

      ImageResource imageResource = categoryImageService.get(categoryId, filename, categoryImageBean.getMimeType());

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
      ImageResource imageResource = categoryImageService.getDefaultCategoryImage();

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
