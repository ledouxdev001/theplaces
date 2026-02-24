package com.hogo.places.srvc.core.utils;

public class StringCleanUpUtils {

   public String clean(String value) {
      return value != null ? value.trim()
              .strip() : null;
   }
}
