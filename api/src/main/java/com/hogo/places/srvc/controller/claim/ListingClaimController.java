package com.hogo.places.srvc.controller.claim;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.claim.AddListingClaimRequest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/claims", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListingClaimController extends AbstractController {
   private ListingClaimService listingClaimService;
   private SessionComponent sessionComponent;

   public ListingClaimController(ListingClaimService listingClaimService, SessionComponent sessionComponent) {
      this.listingClaimService = listingClaimService;
      this.sessionComponent = sessionComponent;
   }

   @Transactional
   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public CreateListingClaimResponse create(@Validated @RequestBody CreateListingClaimRequest createListingClaimRequest,
                                       @PathVariable Long listingId) {

      String userId = sessionComponent.getUser();
      CreateListingClaimResponse createListingClaimResponse = new CreateListingClaimResponse();

      if(userId != null) {
         AddListingClaimRequest addListingClaimRequest = AddListingClaimRequest.builder()
                 .listingId(listingId)
                 .message(createListingClaimRequest.getMessage())
                 .userId(Long.parseLong(userId))
                 .build();

         ListingClaimBean listingClaimBean = listingClaimService.create(addListingClaimRequest);

         //prepare response
         createListingClaimResponse.setId(listingClaimBean.getId());
      }

      return createListingClaimResponse;
   }

   @DeleteMapping(path = "/{claimId}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable Long listingId, @PathVariable Long claimId) {
      String userId = sessionComponent.getUser();
      if(userId != null) {
         listingClaimService.delete(listingId, claimId);
      }
   }
}
