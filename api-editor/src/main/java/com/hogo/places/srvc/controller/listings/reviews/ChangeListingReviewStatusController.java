package com.hogo.places.srvc.controller.listings.reviews;

import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{id}/reviews", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeListingReviewStatusController {

   private final ListingReviewService listingReviewService;

   public ChangeListingReviewStatusController(ListingReviewService listingReviewService) {
      this.listingReviewService = listingReviewService;
   }

   @PutMapping(path = "/{reviewId}/hidden")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public ChangeListingReviewStatusResponse changeStatusToHidden(@PathVariable(name = "reviewId") Long reviewId){
      ListingReviewBean listingReviewBean = listingReviewService.changeStatusToHidden(reviewId);

      return ChangeListingReviewStatusResponse.builder()
              .id(listingReviewBean.getId())
              .build();
   }
}
