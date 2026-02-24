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
@RequestMapping(path = "/v1/listings/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeListingStatusController {

   private final ListingService listingService;

   public ChangeListingStatusController(ListingService listingService) {
      this.listingService = listingService;
   }

   @PutMapping(path = "/inreview")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void ChangeStatusToInReview(@PathVariable Long id){
      listingService.ChangeStatusToInReview(id);
   }

   @PutMapping(path = "/rejected")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void ChangeStatusToRejected(@PathVariable Long id) {
      listingService.changeStatusToRejected(id);
   }

   @PutMapping(path = "/online")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void ChangeStatusToOnline(@PathVariable Long id){
      listingService.ChangeStatusToOnline(id);
   }
}
