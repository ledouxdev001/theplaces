package com.hogo.places.srvc.controller.listings;

import com.hogo.places.srvc.core.listing.ListingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeListingAuthorController {
   private ListingService listingService;

   public ChangeListingAuthorController(ListingService listingService) {
      this.listingService = listingService;
   }

   @PutMapping(path = "/authors/{authorId}/claims/{claimId}")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void changeListingAuthor(@PathVariable("listingId") Long listingId, @PathVariable("authorId") Long authorId,
                                   @PathVariable("claimId") Long claimId) {
      listingService.setUserAsListingAuthor(listingId, authorId, claimId);
   }
}
