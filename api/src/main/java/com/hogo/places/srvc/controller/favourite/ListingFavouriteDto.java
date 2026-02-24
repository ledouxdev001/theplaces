package com.hogo.places.srvc.controller.favourite;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;

import java.util.List;

public class ListingFavouriteDto {
   private Long listingId;
   private String listingName;
   private List<LightCategoryDto> categories;

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public String getListingName() {
      return listingName;
   }

   public void setListingName(String listingName) {
      this.listingName = listingName;
   }

   public List<LightCategoryDto> getCategories() {
      return categories;
   }

   public void setCategories(List<LightCategoryDto> categories) {
      this.categories = categories;
   }
}
