package com.hogo.places.srvc.core;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Language {
   EN, FR;

   @JsonCreator
   public static Language parse(String lang) {
      return Arrays.stream(values())
                      .filter(language -> language.getCode().equalsIgnoreCase(lang))
                      .findFirst()
                      .orElse(EN);
   }

   @JsonValue
   public String getCode() {
      return name().toLowerCase();
   }

   @Override
   public String toString() {
      return name().toLowerCase();
   }
}
