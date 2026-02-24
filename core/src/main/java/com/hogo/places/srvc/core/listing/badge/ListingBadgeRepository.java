package com.hogo.places.srvc.core.listing.badge;

import java.util.Optional;

public interface ListingBadgeRepository {
   Optional<ListingBadgeBean> findByListingId(Long listingId);
   ListingBadgeBean save(ListingBadgeBean listingBadgeBean);
}
