package com.hogo.places.srvc.core.listing.feature;

import java.util.List;

public interface ListingFeatureService {

   void update(Long listingId, Long actingUserId, List<String> featureIds);
}
