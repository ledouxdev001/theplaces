package com.hogo.places.srvc.controller.category;

import com.hogo.places.srvc.core.configuration.category.AddCategoryDescriptionRequest;
import com.hogo.places.srvc.core.configuration.category.AddCategoryImageRequest;
import com.hogo.places.srvc.core.configuration.category.AddCategoryRequest;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/categories/transfer", produces = MediaType.APPLICATION_JSON_VALUE)
public class CategoryEditorController {
   private CategoryService categoryService;

   public CategoryEditorController(CategoryService categoryService) {
      this.categoryService = categoryService;
   }

   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public void updateCategoriesData(@Validated @RequestBody List<CategoryEditorRequest> categoryEditorRequests){
      List<AddCategoryRequest> requests = categoryEditorRequests.stream()
                      .map(categoryEditorRequest -> AddCategoryRequest.builder()
                              .id(categoryEditorRequest.getId())
                              .icon(categoryEditorRequest.getIcon())
                              .code(categoryEditorRequest.getCode())
                              .image(categoryEditorRequest.getImage())
                              .displayOnHomePage(categoryEditorRequest.isDisplayOnHomePage())
                              .parentId(categoryEditorRequest.getParentId())
                              .visible(categoryEditorRequest.isVisible())
                              .homePageColor(categoryEditorRequest.getHomePageColor())
                              .addCategoryImageRequest(buildCategoryImageRequest(categoryEditorRequest))
                              .descriptions(categoryEditorRequest.getDescriptions()
                                      .stream()
                                      .map(categoryDescriptionEditorRequest -> AddCategoryDescriptionRequest.builder()
                                              .id(categoryDescriptionEditorRequest.getId())
                                              .categoryId(categoryDescriptionEditorRequest.getCategoryId())
                                              .name(categoryDescriptionEditorRequest.getName())
                                              .language(categoryDescriptionEditorRequest.getLanguage())
                                              .description(categoryDescriptionEditorRequest.getDescription())
                                              .build())
                                      .collect(Collectors.toList()))
                              .build())
                     .collect(Collectors.toList());

      categoryService.updateCategoriesData(requests);
   }

   private List<AddCategoryImageRequest> buildCategoryImageRequest(CategoryEditorRequest categoryEditorRequest){
      if (!categoryEditorRequest.getCategoryImageRequest().isEmpty()) {
         return categoryEditorRequest.getCategoryImageRequest()
                 .stream()
                 .map(categoryImageRequest -> AddCategoryImageRequest.builder()
                           .id(categoryImageRequest.getId())
                           .categoryId(categoryImageRequest.getCategoryId())
                           .clientId(categoryImageRequest.getClientId())
                           .extension(categoryImageRequest.getExtension())
                           .mimeType(categoryImageRequest.getMimeType())
                           .originalName(categoryImageRequest.getOriginalName())
                           .deleted(categoryImageRequest.isDeleted())
                 .build())
                 .collect(Collectors.toList());
      }
      return new ArrayList<>();
   }
}
