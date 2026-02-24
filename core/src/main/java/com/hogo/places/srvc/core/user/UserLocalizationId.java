package com.hogo.places.srvc.core.user;

import java.io.Serializable;

public class UserLocalizationId implements Serializable {
   private String countryId;
   private Long stateId;
   private Long cityId;
   private Long userId;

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

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }
}
