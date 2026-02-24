package com.hogo.places.srvc.core.listing.claim;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ListingClaimStatus {
   NEW, IN_REVIEW, REVIEWED, CLOSED;

   @JsonValue
   public String getStatus() {
      return name().toLowerCase();
   }

   @JsonCreator
   public static ListingClaimStatus fromString(String type) {
      ListingClaimStatus status = null;
      
      for(ListingClaimStatus t : values()) {
         if(t.getStatus().equalsIgnoreCase(type)) {
            status = t;
            break;
         }
      }
      return status;
   }
}
