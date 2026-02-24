package com.hogo.places.srvc.controller.create.location;

import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class ListingLocationRequest {
   @NotEmpty
   private String countryId;
   @NotNull
   private Long stateId;
   @NotNull
   private Long cityId;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s.,]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String fullAddress;
   @NotEmpty
   @Pattern(regexp = "^[0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be numeric")
   @Length(min = 10, max = 10, message = "Length should be 10")
   private String phoneNumber;
   @Pattern(regexp = "^(https?:?\\/\\/)?(www\\.)[-a-zA-Z0-9_]{1,256}\\.[-a-zA-Z0-9()]{1,6}\\b(?:[-a-zA-Z0-9()_\\/]*)$",
           flags = Pattern.Flag.CANON_EQ, message = "website not valid")
   private String website;
   private boolean hidden;



   public String getCountryId() {
      return countryId;
   }

   public void setCountryId(String countryId) {
      this.countryId = countryId;
   }

   public Long getStateId() {
      return stateId;
   }

   public void setStateId(Long stateId) {
      this.stateId = stateId;
   }

   public Long getCityId() {
      return cityId;
   }

   public void setCityId(Long cityId) {
      this.cityId = cityId;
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
