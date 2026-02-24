package com.hogo.places.srvc.controller.configuration;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder
public class CategoryDto extends LightCategoryDto {
   private static final long serialVersionUID = 1L;

   private String image;
   private Long listingCount;
   private Boolean displayOnHomePage;
   private String homePageColor;
   private boolean enabled;
}
