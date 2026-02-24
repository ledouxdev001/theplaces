package com.hogo.places.srvc.core.listing.pricing;

import java.util.List;
import java.util.Optional;

public interface ListingPricingRepository {
   ListingPricingBean saveAndFlush(ListingPricingBean listingPricingBean);
   ListingPricingBean save(ListingPricingBean listingPricingBean);
   Optional<ListingPricingBean> findById(Long pricingId);
   Optional<ListingPricingBean> findByListingId(Long listingId);
   List<ListingPricingBean> findAll();
   Optional<ListingPricingBean> findByListingIdAndType(Long listingId, TypeOfPricing pricingId);
}
