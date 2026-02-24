package com.hogo.places.srvc.core.configuration.category;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AddCategoryImageRequest {
   private Long id;
   private Long categoryId;
   private String clientId;
   private String originalName;
   private String extension;
   private String mimeType;
   private boolean deleted;
}
