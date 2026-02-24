package com.hogo.places.srvc.core.listing.feature;

import java.util.List;

public interface ListingFeatureRepository {
   ListingFeatureBean saveAndFlush(ListingFeatureBean listingFeatureBean);

   void flush();

   void deleteAllInBatch(Iterable<ListingFeatureBean> entities);

   List<ListingFeatureBean> findByListingId(Long id);
}
