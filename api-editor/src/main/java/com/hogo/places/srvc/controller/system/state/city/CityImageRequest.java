package com.hogo.places.srvc.controller.system.state.city;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CityImageRequest {
   private Long id;
   private Long cityId;
   private String clientId;
   private String originalName;
   private String extension;
   private String mimeType;
   private boolean deleted;
}
