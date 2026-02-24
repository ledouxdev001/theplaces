package com.hogo.places.srvc.controller.edit.location;

import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class EditListingLocationRequest {

   private Long id;
   @NotEmpty
   private String country;
   @NotNull
   private Long state;
   @NotNull
   private Long city;
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;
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
