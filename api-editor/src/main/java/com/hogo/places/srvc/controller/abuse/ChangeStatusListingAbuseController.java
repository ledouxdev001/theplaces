package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/abuses", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeStatusListingAbuseController {

   private ListingService listingService;
   private ListingAbuseService listingAbuseService;

   public ChangeStatusListingAbuseController(ListingService listingService, ListingAbuseService listingAbuseService) {
      this.listingService = listingService;
      this.listingAbuseService = listingAbuseService;
   }

   @Transactional
   @PutMapping(path = "/{id}/accepted")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void changeStatusToAccepted (@PathVariable(name = "id") Long id){
      ListingAbuseBean listingAbuseBean = listingAbuseService.changeStatusToAccepted(id);
      listingService.disable(listingAbuseBean.getListingId());
   }

   @Transactional
   @PutMapping(path = "/{id}/inreview")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void changeStatusToInReview (@PathVariable(name = "id") Long id){
      ListingAbuseBean listingAbuseBean = listingAbuseService.changeStatusToInReview(id);
   }

   @Transactional
   @PutMapping(path = "/{id}/reviewed")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void changeStatusToReviewed (@PathVariable(name = "id") Long id){
      ListingAbuseBean listingAbuseBean = listingAbuseService.changeStatusToReviewed(id);
      listingService.enable(listingAbuseBean.getListingId());
   }

   @Transactional
   @PutMapping(path = "/{id}/closed")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void changeStatusToClosed (@PathVariable(name = "id") Long id){
      ListingAbuseBean listingAbuseBean = listingAbuseService.changeStatusToClosed(id);
   }
}
