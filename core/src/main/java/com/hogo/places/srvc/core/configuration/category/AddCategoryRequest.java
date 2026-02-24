package com.hogo.places.srvc.core.configuration.category;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AddCategoryRequest {
   private Long id;
   private String icon;
   private String image;
   private boolean visible;
   private String code;
   private Long parentId;
   private  boolean displayOnHomePage;
   private String homePageColor;
   private List<AddCategoryImageRequest> addCategoryImageRequest;
   private List<AddCategoryDescriptionRequest> descriptions;
}
