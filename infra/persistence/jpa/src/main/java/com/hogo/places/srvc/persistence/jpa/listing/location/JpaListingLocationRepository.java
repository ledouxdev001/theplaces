package com.hogo.places.srvc.persistence.jpa.listing.location;

import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingLocationRepository extends JpaRepository<ListingLocationBean, Long>,
                                                                                          ListingLocationRepository {
   @Query("SELECT loc FROM listing_locations loc WHERE loc.listingId =:listingId and loc.countryId =:countryId")
   ListingLocationBean getListingLocationByCountry(@Param("listingId") Long listingId,
                                                   @Param("countryId") String countryId);

   @Query("SELECT loc FROM listing_locations loc WHERE loc.defaultLocation = true and loc.listingId =:listingId")
   ListingLocationBean getDefaultLocationByListing(@Param("listingId") Long listingId);

   @Query("SELECT loc FROM listing_locations loc " +
           "WHERE loc.listingId =:listingId and loc.countryId =:countryId " +
           "      and loc.cityId =:cityId and loc.stateId =:stateId")
   ListingLocationBean findByListingIdCountryStateCity(@Param("listingId") Long listingId,
                                                       @Param("countryId") String countryId,
                                                       @Param("stateId") Long stateId,
                                                       @Param("cityId") Long cityId);
}
