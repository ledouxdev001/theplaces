package com.hogo.places.srvc.core.listing.abuse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ListingAbuseStatus {
   NEW, IN_REVIEW, REVIEWED, ACCEPTED, CLOSED;

   @JsonValue
   public String getStatus() {
      return name().toLowerCase();
   }

   @JsonCreator
   public static ListingAbuseStatus fromString(String type) {
      ListingAbuseStatus status = null;
      
      for(ListingAbuseStatus t : values()) {
         if(t.getStatus().equalsIgnoreCase(type)) {
            status = t;
            break;
         }
      }
      return status;
   }
}
