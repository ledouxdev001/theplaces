package com.hogo.places.srvc.core.system.country;

public class CityListingCount {
   private Long cityId;
   private Long listingCount;

   public Long getCityId() {
      return cityId;
   }

   public CityListingCount(Long cityId, Long listingCount) {
      this.cityId = cityId;
      this.listingCount = listingCount;
   }

   public void setCityId(Long cityId) {
      this.cityId = cityId;
   }

   public Long getListingCount() {
      return listingCount;
   }

   public void setListingCount(Long listingCount) {
      this.listingCount = listingCount;
   }
}
