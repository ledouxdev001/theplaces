package com.hogo.places.srvc.controller.category;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class CategoryImageRequest {
   @NotNull
   private Long id;
   @NotNull
   private Long categoryId;
   @NotEmpty
   private String clientId;
   @NotEmpty
   private String originalName;
   @NotEmpty
   private String extension;
   @NotEmpty
   private String mimeType;
   private boolean deleted;
}
