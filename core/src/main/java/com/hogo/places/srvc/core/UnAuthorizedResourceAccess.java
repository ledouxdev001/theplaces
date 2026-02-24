package com.hogo.places.srvc.core;

public class UnAuthorizedResourceAccess extends RuntimeException {

   private Long listingId;
   private Long actingUserId;

   public UnAuthorizedResourceAccess(Long listingId, Long actingUserId) {
      this.listingId = listingId;
      this.actingUserId = actingUserId;
   }

   public Long getListingId() {
      return listingId;
   }
}
