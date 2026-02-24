package com.hogo.places.srvc.controller.user;


public class EditUserProfileRequest {
   private String firstName;
   private String lastName;
   private String phoneNumber;
   private String countryId;
   private String cityId;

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

   public String getCityId() {
      return cityId;
   }

   public void setCityId(String cityId) {
      this.cityId = cityId;
   }
}
