package com.hogo.places.srvc.core.listing.openhour;

import java.util.List;

public interface ListingOpenHourRepository {
   ListingOpenHourBean findListingOpenHourByDay(DayType day, Long listingId);
   List<ListingOpenHourBean> findAll();
   List<ListingOpenHourBean> findByListingId(Long listingId);
   ListingOpenHourBean save(ListingOpenHourBean listingOpenHourBean);
   void deleteById(Long Id);
}
