package com.hogo.places.srvc.core.listing.openhour;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum DayType {
   SATURDAY, SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY;

   @JsonCreator
   public static DayType parse(String day) {
      return Arrays.stream(values())
              .filter(dayType -> dayType.getCode().equalsIgnoreCase(day))
              .findFirst()
              .get();
   }

   @JsonValue
   public String getCode(){
      return name().toLowerCase();
   }

   @Override
   public String toString() {
      return name().toLowerCase();
   }
}
