package com.hogo.places.srvc.controller.user;


import com.hogo.places.srvc.controller.user.picture.UserProfilePicture;

public class GetProfileResponse {
   private boolean success;
   private Long id;
   private String firstName;
   private String lastName;
   private String language;
   private String phoneNumber;
   private String countryId;
   private Long cityId;
   private UserProfilePicture picture;

   public boolean isSuccess() {
      return success;
   }

   public void setSuccess(boolean success) {
      this.success = success;
   }

   public String getFirstName() {
      return firstName;
   }

   public void setFirstName(String firstName) {
      this.firstName = firstName;
   }

   public String getLastName() {
      return lastName;
   }

   public void setLastName(String lastName) {
      this.lastName = lastName;
   }

   public String getLanguage() {
      return language;
   }

   public void setLanguage(String language) {
      this.language = language;
   }

   public String getPhoneNumber() {
      return phoneNumber;
   }

   public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
   }

   public String getCountryId() {
      return countryId;
   }

   public void setCountryId(String countryId) {
      this.countryId = countryId;
   }

   public Long getCityId() {
      return cityId;
   }

   public void setCityId(Long cityId) {
      this.cityId = cityId;
   }

   public UserProfilePicture getPicture() {
      return picture;
   }

   public void setPicture(UserProfilePicture picture) {
      this.picture = picture;
   }

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }
}
