package com.hogo.places.srvc.core.configuration.banner;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBannerImageRequest {
   private Long id;
   private String clientId;
   private String originalName;
   private String extension;
   private String mimeType;
   private boolean enabled;
   private boolean defaultImage;
   private boolean deleted;
}
