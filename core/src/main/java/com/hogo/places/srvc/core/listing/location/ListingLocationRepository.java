package com.hogo.places.srvc.core.listing.location;

import java.util.List;
import java.util.Optional;

public interface ListingLocationRepository {
   ListingLocationBean saveAndFlush(ListingLocationBean listingLocationBean);
   ListingLocationBean save(ListingLocationBean listingLocationBean);

   List<ListingLocationBean> findAll();
   Optional<ListingLocationBean> findById(Long id);
   ListingLocationBean getDefaultLocationByListing(Long listingId);
   List<ListingLocationBean> findByListingId(Long listing);
   ListingLocationBean findByListingIdCountryStateCity(Long listingId,
                                                       String countryId,
                                                       Long stateId,
                                                       Long cityId);

   void deleteById(Long id);

}
