package com.hogo.places.srvc.core.listing.pricing;

public interface ListingPricingService {
   ListingPricingBean create(Long listingId,Long actingUserId, UpdateListingPricingRequest updateListingPricingRequest);
   ListingPricingBean save(Long listingId, Long actingUserId, Long pricingId, UpdateListingPricingRequest updateListingPricingRequest);
   ListingPricingBean findByListingId(Long listingId);
}
