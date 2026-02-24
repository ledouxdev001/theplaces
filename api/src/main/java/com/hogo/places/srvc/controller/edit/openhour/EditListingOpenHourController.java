package com.hogo.places.srvc.controller.edit.openhour;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.openhour.EditListingOpenHourRequest;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourService;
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
@RequestMapping(path = "/v1/listings/{listingId}/openhours", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingOpenHourController extends AbstractController {

   private ListingOpenHourService listingOpenHourService;
   private SessionComponent sessionComponent;

   public EditListingOpenHourController(ListingOpenHourService listingOpenHourService, SessionComponent sessionComponent) {
      this.listingOpenHourService = listingOpenHourService;
      this.sessionComponent = sessionComponent;
   }


   @PutMapping(path = "/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingOpenHourResponse edit(@PathVariable(value = "listingId") Long listingId,
                                           @Validated @RequestBody EditListingOpenHourRequest editListingOpenHourRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);
      EditListingOpenHourResponse editListingOpenHourResponse = new EditListingOpenHourResponse();

      listingOpenHourService.updateOpenHours(listingId, ownerId, editListingOpenHourRequest);

      editListingOpenHourResponse.setSuccess(true);

      return editListingOpenHourResponse;
   }
}
