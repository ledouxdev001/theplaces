package com.hogo.places.srvc.core.listing.social;

public enum ListingSocialType {
   FACEBOOK, YOUTUBE, INSTAGRAM, TWITTER, LINKEDIN, TIKTOK;
   
   public String getType() {
      return name().toLowerCase();
   }
   
   public static ListingSocialType fromInt(String type) {
      ListingSocialType listingSocialType = null;
      
      for(ListingSocialType t : values()) {
         if(t.getType().equalsIgnoreCase(type)) {
            listingSocialType = t;
            break;
         }
      }
      return listingSocialType;
   }
}
