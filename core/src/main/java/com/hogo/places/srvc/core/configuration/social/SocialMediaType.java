package com.hogo.places.srvc.core.configuration.social;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum SocialMediaType {
   FACEBOOK, TWITTER, INSTAGRAM, YOUTUBE, LINKEDIN, TIKTOK;

   @JsonCreator
   public static SocialMediaType parse(String social) {
      return Arrays.stream(values())
                      .filter(media -> media.name().equalsIgnoreCase(social))
                      .findFirst()
                      .orElseThrow(() -> new UnsupportedOperationException(social + " not supported"));
   }

   @JsonValue
   public String getType() {
      return name();
   }
}
