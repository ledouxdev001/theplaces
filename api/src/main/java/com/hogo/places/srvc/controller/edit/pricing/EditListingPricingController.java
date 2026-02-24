package com.hogo.places.srvc.controller.edit.pricing;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.pricing.UpdateListingPricingRequest;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/pricing", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingPricingController {
   private ListingPricingService listingPricingService;
   private SessionComponent sessionComponent;

   public EditListingPricingController(ListingPricingService listingPricingService, SessionComponent sessionComponent) {
      this.listingPricingService = listingPricingService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping(path = "/")
   @ResponseStatus(HttpStatus.CREATED)
   public EditListingPricingResponse create(@PathVariable(value = "listingId") Long listingId,
                                            @Validated @RequestBody EditListingPricingRequest editPricingRequest){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingPricingResponse editListingPricingResponse = new EditListingPricingResponse();
      UpdateListingPricingRequest updateListingPricingRequest = updatePricingRequest(editPricingRequest);
      ListingPricingBean listingPricingBean = listingPricingService.create(listingId, ownerId,
              updateListingPricingRequest);
      editListingPricingResponse.setId(listingPricingBean.getId());

      return editListingPricingResponse;
   }

   @PutMapping(path = "/{pricingId}/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingPricingResponse edit(@PathVariable(value = "listingId") Long listingId,
                                          @PathVariable(value = "pricingId") Long pricingId,
                                          @Validated @RequestBody EditListingPricingRequest editListingPricingRequest){

      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingPricingResponse editListingPricingResponse = new EditListingPricingResponse();
      UpdateListingPricingRequest updateListingPricingRequest = updatePricingRequest(editListingPricingRequest);
      ListingPricingBean listingPricingBean = listingPricingService.save(listingId, ownerId, pricingId,
              updateListingPricingRequest);

      editListingPricingResponse.setId(listingPricingBean.getId());
      return editListingPricingResponse;
   }


   private UpdateListingPricingRequest updatePricingRequest(EditListingPricingRequest editListingPricingRequest){
      UpdateListingPricingRequest pricingRequest = UpdateListingPricingRequest.builder()
              .maxPrice(editListingPricingRequest.getMaxPrice())
              .minPrice(editListingPricingRequest.getMinPrice())
              .type(editListingPricingRequest.getType())
              .currencyId(editListingPricingRequest.getCurrencyId())
              .build();
      return pricingRequest;
   }
}