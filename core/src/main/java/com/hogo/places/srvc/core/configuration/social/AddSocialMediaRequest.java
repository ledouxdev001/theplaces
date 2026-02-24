package com.hogo.places.srvc.core.configuration.social;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddSocialMediaRequest {
   private SocialMediaType socialMediaType;
   private String icon;
   private boolean visible;
}
