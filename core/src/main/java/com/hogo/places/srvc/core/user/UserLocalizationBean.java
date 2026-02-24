package com.hogo.places.srvc.core.user;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "user_localizations")
@Table(name = "user_localizations")
@IdClass(UserLocalizationId.class)
public class UserLocalizationBean {
   @Id
   @Column(name = "country_id")
   private String countryId;
   @Id
   @Column(name = "state_id")
   private Long stateId;
   @Id
   @Column(name = "city_id")
   private Long cityId;
   @Id
   @Column(name = "user_id")
   private Long userId;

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

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }

   public Long getStateId() {
      return stateId;
   }

   public void setStateId(Long stateId) {
      this.stateId = stateId;
   }
}
