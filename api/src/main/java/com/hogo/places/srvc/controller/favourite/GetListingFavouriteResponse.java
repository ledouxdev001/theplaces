package com.hogo.places.srvc.controller.favourite;

import java.util.List;

public class GetListingFavouriteResponse {
   private List<ListingFavouriteDto> favourites;

   public List<ListingFavouriteDto> getFavourites() {
      return favourites;
   }

   public void setFavourites(List<ListingFavouriteDto> favourites) {
      this.favourites = favourites;
   }
}
