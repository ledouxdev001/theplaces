package com.hogo.places.srvc.controller.configuration;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder
public class LightCategoryDto {
   private static final long serialVersionUID = 1L;

   private Long id;
   private String icon;
   private String code;
   private String parentId;
   private String name;
   private boolean defaultCategory;
}
