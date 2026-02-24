package com.hogo.places.srvc.controller.configuration;


import com.hogo.places.srvc.core.configuration.social.SocialMediaType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class SocialMediaDto {
   private String id;
   private SocialMediaType type;
   private String icon;
   private boolean enabled;
}
