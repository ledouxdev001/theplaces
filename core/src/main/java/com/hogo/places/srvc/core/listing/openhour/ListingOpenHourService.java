package com.hogo.places.srvc.core.listing.openhour;

public interface ListingOpenHourService {
   ListingOpenHourBean findListingOpenHourByDay(DayType day, Long listingId);
   void updateOpenHours(Long listingId, Long ownerId, EditListingOpenHourRequest editListingOpenHourRequest);

}
