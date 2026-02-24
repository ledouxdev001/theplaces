package com.hogo.places.srvc.core.listing.reviews;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ListingReviewRepository {
   ListingReviewBean save(ListingReviewBean ListingReviewBean);
   Optional<ListingReviewBean> findById(Long reviewId);
   List<ListingReviewBean> findAvailableByListing(Long listingId);
   List<ListingReviewBean> findAll();

   Long countByListingIdAndDeleted(Long listingId);
   Optional<BigDecimal> getRatingByListingId (Long listingId);

   List<ListingReviewBean> findByParentIdAndDeletedIsFalse(Long reviewId);
}