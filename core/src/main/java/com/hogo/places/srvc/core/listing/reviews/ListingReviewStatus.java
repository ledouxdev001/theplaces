package com.hogo.places.srvc.core.listing.reviews;

public enum ListingReviewStatus {
   HIDDEN, ONLINE;
   
   public String getStatus() {
      return name().toLowerCase();
   }
   
   public static ListingReviewStatus fromString(String type) {
      ListingReviewStatus status = null;
      
      for(ListingReviewStatus t : values()) {
         if(t.getStatus().equalsIgnoreCase(type)) {
            status = t;
            break;
         }
      }
      return status;
   }
}
