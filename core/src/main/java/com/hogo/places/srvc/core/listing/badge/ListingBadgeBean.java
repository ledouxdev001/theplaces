package com.hogo.places.srvc.core.listing.badge;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "listing_badges")
@Table(name = "listing_badges")
public class ListingBadgeBean {
   @Id
   @SequenceGenerator(name = "listing_badges_id_sequence", sequenceName = "listing_badges_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_badges_id_sequence")
   private Long id;
   @Column(name = "listing_id")
   private Long listingId;
   @Column(name = "review_count")
   private Long reviewCount;
   private Long favourites;
   private boolean  featured;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public Long getReviewCount() {
      return reviewCount;
   }

   public void setReviewCount(Long reviewCount) {
      this.reviewCount = reviewCount;
   }

   public Long getFavourites() {
      return favourites;
   }

   public void setFavourites(Long favourites) {
      this.favourites = favourites;
   }

   public boolean isFeatured() {
      return featured;
   }

   public void setFeatured(boolean featured) {
      this.featured = featured;
   }
}
