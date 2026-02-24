package com.hogo.places.srvc.core.configuration.banner;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum BannerType {
   MOBILE, WEB;

   @JsonCreator
   public static BannerType parse(String banner) {
      return Arrays.stream(values())
              .filter(b -> b.name().equalsIgnoreCase(banner))
              .findFirst()
              .orElseThrow(()-> new UnsupportedOperationException(banner + " not supported"));
   }

   @JsonValue
   public String getType() {
      return name();
   }
}
