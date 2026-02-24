package com.hogo.places.srvc.core.configuration.banner;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum BannerSection {
   HOME, ITEM;

   @JsonCreator
   public static BannerSection parse(String section) {
      return Arrays.stream(values())
              .filter(s -> s.name().equalsIgnoreCase(section))
              .findFirst()
              .orElseThrow(()-> new UnsupportedOperationException(section + " not supported"));
   }

   @JsonValue
   public String getType() {
      return name();
   }
}
