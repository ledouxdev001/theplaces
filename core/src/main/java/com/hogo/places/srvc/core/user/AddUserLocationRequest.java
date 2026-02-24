package com.hogo.places.srvc.core.user;

public class AddUserLocationRequest {
   private String countryId;
   private Long cityId;
   private Long stateId;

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

   public Long getStateId() {
      return stateId;
   }

   public void setStateId(Long stateId) {
      this.stateId = stateId;
   }
}
