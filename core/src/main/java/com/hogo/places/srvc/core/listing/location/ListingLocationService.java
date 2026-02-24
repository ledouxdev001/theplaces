package com.hogo.places.srvc.core.listing.location;


public interface ListingLocationService {
   ListingLocationBean create(Long listingId, Long actingUserId,
                              UpdateListingLocationRequest updateListingLocationRequest);
   ListingLocationBean save(Long listingId, Long locationId, Long actingUserId,
                            UpdateListingLocationRequest updateListingLocationRequest);

   void delete(Long listingId, Long locationId, Long actingUserId);

   ListingLocationBean setAsDefault(Long locationId, Long listingId, Long actingUserId);
   ListingLocationBean getDefaultLocation(Long listingId);
}
