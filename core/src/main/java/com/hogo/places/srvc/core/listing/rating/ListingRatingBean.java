package com.hogo.places.srvc.core.listing.rating;

import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity(name = "listing_ratings")
@Table(name = "listing_ratings")
public class ListingRatingBean extends BaseBean implements Serializable {
   private static final long serialVersionUID = 1L;
   @Id
   @SequenceGenerator(name = "listing_ratings_id_sequence", sequenceName = "listing_ratings_id_sequence" , allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE , generator = "listing_ratings_id_sequence")
   private Long id;
   @Column(name = "listing_id")
   private Long listingId;
   private BigDecimal rating;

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

   public BigDecimal getRating() {
      return rating;
   }

   public void setRating(BigDecimal rating) {
      this.rating = rating;
   }
}
