package com.hogo.places.srvc.controller.listings.claim;

import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/claims/{claimId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeListingClaimStatusController {

    private final ListingClaimService listingClaimService;

    public ChangeListingClaimStatusController(ListingClaimService listingClaimService) {
        this.listingClaimService = listingClaimService;
    }

    @PutMapping(path = "/in_review")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public void changeStatusToInReview(@PathVariable(name = "claimId") Long claimId){
        listingClaimService.changeStatusToInReview(claimId);
    }

    @PutMapping(path = "/closed")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public void changeStatusToClosed(@PathVariable(name = "claimId") Long claimId){
        listingClaimService.changeStatusToClosed(claimId);
    }

    @PutMapping(path = "/reviewed")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public void changeStatusToReviewed(@PathVariable(name = "claimId") Long claimId){
        listingClaimService.changeStatusToReviewed(claimId);
    }
}
