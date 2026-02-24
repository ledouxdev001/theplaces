package com.hogo.places.srvc.core.listing.favourite;

import java.io.Serializable;

public class ListingFavouriteId implements Serializable {
   private Long listingId;
   private Long userId;

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }
}
