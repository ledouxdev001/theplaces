package com.hogo.places.srvc.core.listing.favourite;

import java.util.List;
import java.util.Optional;

public interface ListingFavouriteService {

   ListingFavouriteBean create(Long  userId, Long listingId);
   void remove(Long userId, Long listingId);
   List<ListingFavouriteBean> getByUserId(Long userId);
   Optional<ListingFavouriteBean> findByListingIdAndUserId(Long listingId, Long  userId);
}