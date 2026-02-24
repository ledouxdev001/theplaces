package com.hogo.places.srvc.controller.edit.location;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationService;
import com.hogo.places.srvc.core.listing.location.UpdateListingLocationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/locations", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingLocationController extends AbstractController {
   private ListingService listingService;

   private SessionComponent sessionComponent;

   private ListingLocationService listingLocationService;

   public EditListingLocationController(ListingService listingService, SessionComponent sessionComponent,
                                        ListingLocationService listingLocationService) {
      this.listingService = listingService;
      this.sessionComponent = sessionComponent;
      this.listingLocationService = listingLocationService;
   }

   @PostMapping(path = "/")
   @ResponseStatus(HttpStatus.CREATED)
   public EditListingLocationResponse create(@PathVariable(value = "listingId") Long listingId,
                                     @Validated @RequestBody EditListingLocationRequest editListingLocationRequest) {

      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingLocationResponse editListingLocationResponse = new EditListingLocationResponse();
      UpdateListingLocationRequest updateListingLocationRequest = updateListingLocation(editListingLocationRequest);

      ListingLocationBean listingLocationBean = listingLocationService.create(listingId, ownerId,
              updateListingLocationRequest);
      editListingLocationResponse.setId(listingLocationBean.getId());

      return editListingLocationResponse;
   }

   @PutMapping(path = "/{locationId}/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingLocationResponse edit(@PathVariable(value = "listingId") Long listingId,
                                            @PathVariable(name = "locationId", required = false) Long locationId,
                                      @Validated @RequestBody EditListingLocationRequest editListingLocationRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingLocationResponse editListingLocationResponse = new EditListingLocationResponse();
      UpdateListingLocationRequest updateListingLocationRequest = updateListingLocation(editListingLocationRequest);

      ListingLocationBean listingLocationBean = listingLocationService.save(listingId, locationId, ownerId,
                                                                                       updateListingLocationRequest);
      editListingLocationResponse.setId(listingLocationBean.getId());

      return editListingLocationResponse;
   }

   @PutMapping(path ="/{locationId}/default")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingLocationResponse setAsDefault(@PathVariable(value = "listingId") Long listingId,
                                                            @PathVariable(value = "locationId") Long locationId) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }

      Long ownerId = Long.parseLong(userId);
      EditListingLocationResponse editListingLocationResponse = new EditListingLocationResponse();
         ListingLocationBean listingLocationBean = listingLocationService.setAsDefault(locationId, listingId, ownerId);
         editListingLocationResponse.setId(listingLocationBean.getId());

      return editListingLocationResponse;
   }

   @DeleteMapping(path = "/{locationId}/")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(name = "listingId") Long listingId,
                      @PathVariable(name = "locationId") Long locationId) {

      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long owner = Long.parseLong(userId);
         listingLocationService.delete(listingId, locationId, owner);
   }

   private UpdateListingLocationRequest updateListingLocation(EditListingLocationRequest editListingLocationRequest){
      UpdateListingLocationRequest updateLocationRequest = UpdateListingLocationRequest.builder()
              .id(editListingLocationRequest.getId())
              .city(editListingLocationRequest.getCity())
              .state(editListingLocationRequest.getState())
              .country(editListingLocationRequest.getCountry())
              .emailAddress(editListingLocationRequest.getEmailAddress())
              .fullAddress(editListingLocationRequest.getFullAddress())
              .phoneNumber(editListingLocationRequest.getPhoneNumber())
              .website(editListingLocationRequest.getWebsite())
              .hidden(editListingLocationRequest.isHidden())
              .build();
      return updateLocationRequest;
   }
}