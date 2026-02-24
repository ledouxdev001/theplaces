package com.hogo.places.srvc.core.listing.location;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateListingLocationRequest {
   private Long id;
   private String country;
   private Long state;
   private Long city;
   private String emailAddress;
   private String fullAddress;
   private String phoneNumber;
   private String website;
   private boolean hidden;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getCountry() {
      return country;
   }

   public void setCountry(String country) {
      this.country = country;
   }

   public Long getState() {
      return state;
   }

   public void setState(Long state) {
      this.state = state;
   }

   public Long getCity() {
      return city;
   }

   public void setCity(Long city) {
      this.city = city;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getFullAddress() {
      return fullAddress;
   }

   public void setFullAddress(String fullAddress) {
      this.fullAddress = fullAddress;
   }

   public String getPhoneNumber() {
      return phoneNumber;
   }

   public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
   }

   public String getWebsite() {
      return website;
   }

   public void setWebsite(String website) {
      this.website = website;
   }

   public boolean isHidden() {
      return hidden;
   }

   public void setHidden(boolean hidden) {
      this.hidden = hidden;
   }
}
