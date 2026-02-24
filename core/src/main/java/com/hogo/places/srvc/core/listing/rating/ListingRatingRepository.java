package com.hogo.places.srvc.core.listing.rating;

import java.util.Optional;

public interface ListingRatingRepository {
   Optional<ListingRatingBean> findByListingId(Long listingId);
   ListingRatingBean save(ListingRatingBean listingRatingBean);
}
