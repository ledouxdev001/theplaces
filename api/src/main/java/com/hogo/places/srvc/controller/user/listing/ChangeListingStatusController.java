package com.hogo.places.srvc.controller.user.listing;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.controller.user.claim.GetUserClaimsResponse;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static java.lang.Long.parseLong;

@RestController
@RequestMapping(path = "/v1/listings/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChangeListingStatusController {

   private final ListingService listingService;
   private SessionComponent sessionComponent;
   public ChangeListingStatusController(ListingService listingService, SessionComponent sessionComponent) {
      this.listingService = listingService;
      this.sessionComponent = sessionComponent;
   }

   @PutMapping(path = "/submit")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void submitListing(@PathVariable Long id){

      String userId = sessionComponent.getUser();
      GetUserClaimsResponse response = new GetUserClaimsResponse();
      if(userId == null){
         throw new UnAuthorizedResourceAccess(id, null);
      }
      listingService.submitListing(id, Long.parseLong(userId));
   }

   @PutMapping(path = "/draft")
   @ResponseStatus(code = HttpStatus.ACCEPTED)
   public void cancelSubmissionListing(@PathVariable Long id){

      String userId = sessionComponent.getUser();
      GetUserClaimsResponse response = new GetUserClaimsResponse();
      if(userId == null){
         throw new UnAuthorizedResourceAccess(id, null);
      }
      listingService.cancelSubmissionListing(id, Long.parseLong(userId));
   }
}
