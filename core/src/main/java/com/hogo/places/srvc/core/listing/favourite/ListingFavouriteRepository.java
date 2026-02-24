package com.hogo.places.srvc.core.listing.favourite;

import java.util.List;
import java.util.Optional;

public interface ListingFavouriteRepository {
   ListingFavouriteBean saveAndFlush(ListingFavouriteBean listingFavouriteBean);
   void delete(ListingFavouriteBean listingFavouriteBean);
   Optional<ListingFavouriteBean> findByListingIdAndUserId(Long listingId, Long  userId);
   List<ListingFavouriteBean> findByUserId(Long userId);
}
