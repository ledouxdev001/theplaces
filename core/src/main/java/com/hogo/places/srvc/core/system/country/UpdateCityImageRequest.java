package com.hogo.places.srvc.core.system.country;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UpdateCityImageRequest {
   private Long id;
   private Long cityId;
   private String clientId;
   private String originalName;
   private String extension;
   private String mimeType;
   private boolean deleted;
}
