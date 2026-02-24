package com.hogo.places.srvc.controller.edit.feature;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/features", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingFeatureController {
   private ListingFeatureService listingFeatureService;
   private SessionComponent sessionComponent;

   public EditListingFeatureController(ListingFeatureService listingFeatureService, SessionComponent sessionComponent) {
      this.listingFeatureService = listingFeatureService;
      this.sessionComponent = sessionComponent;
   }

   @PutMapping(path = "/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingFeatureResponse edit(@PathVariable(value = "listingId") Long listingId,
                                       @Validated @RequestBody EditListingFeatureRequest editListingFeatureRequest){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingFeatureResponse editListingFeatureResponse = new EditListingFeatureResponse();

      listingFeatureService.update(listingId, ownerId, editListingFeatureRequest.getFeatureIds());

      editListingFeatureResponse.setSuccess(true);

      return editListingFeatureResponse;
   }
}
