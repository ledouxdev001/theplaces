package com.hogo.places.srvc.core.listing.favourite;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Column;
import java.io.Serializable;

@Entity(name = "listing_favourites")
@Table(name = "listing_favourites")
@IdClass(ListingFavouriteId.class)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingFavouriteBean implements Serializable {
   private static final long serialVersionIUD = 1L;
   @Id
   @Column(name = "user_id")
   private Long userId;
   @Id
   @Column(name = "listing_id")
   private  Long listingId;

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }
}