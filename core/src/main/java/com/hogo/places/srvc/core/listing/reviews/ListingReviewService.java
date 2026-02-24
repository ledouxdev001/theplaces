package com.hogo.places.srvc.core.listing.reviews;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ListingReviewService {

   ListingReviewBean createReview(int rating, String message, Long userId,
                                  Long listingId, LocalDateTime createdAt, Long parentId);
   void removeReview(Long reviewId);
   List<ListingReviewBean> getAllReviews(Long listingId);

   BigDecimal getRatingByListingId(Long listingId);

   Long count(Long listingId);

   ListingReviewBean changeStatusToHidden(Long reviewId);
}