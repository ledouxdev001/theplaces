package com.hogo.places.srvc.core.listing;

public enum ListingStatus {
   DRAFT, WAITING_APPROVAL, IN_REVIEW, REJECTED, SUSPENDED, ONLINE;
   
   public String getStatus() {
      return name().toLowerCase();
   }
   
   public static ListingStatus fromString(String type) {
      ListingStatus status = null;
      
      for(ListingStatus t : values()) {
         if(t.getStatus().equalsIgnoreCase(type)) {
            status = t;
            break;
         }
      }
      return status;
   }
}
