package com.hogo.places.srvc.core.listing.social;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "listing_socials")
@Table(name = "listing_socials")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingSocialBean {
   @Id
   @SequenceGenerator(name = "listing_socials_id_sequence", sequenceName = "listing_socials_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_socials_id_sequence")
   private Long id;

   private String url;

   @Column(name = "listing_id", nullable = false)
   private long listingId;

   @Column(name = "social_media_id", nullable = false)
   private String socialMediaId;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getUrl() {
      return url;
   }

   public void setUrl(String url) {
      this.url = url;
   }

   public long getListingId() {
      return listingId;
   }

   public void setListingId(long listingId) {
      this.listingId = listingId;
   }

   public String getSocialMediaId() {
      return socialMediaId;
   }

   public void setSocialMediaId(String socialMediaId) {
      this.socialMediaId = socialMediaId;
   }
}
