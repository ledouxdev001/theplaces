package com.hogo.places.srvc.controller.edit.description;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.UpdateListingDescriptionRequest;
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
@RequestMapping(path = "/v1/listings", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingDescriptionController extends AbstractController {


   private ListingService listingService;
   private SessionComponent sessionComponent;

   public EditListingDescriptionController(ListingService listingService, SessionComponent sessionComponent) {
      this.listingService = listingService;
      this.sessionComponent = sessionComponent;
   }

   @PutMapping(path = "/{listingId}/descriptions")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingDescriptionResponse EditListingDescriptions(@PathVariable(value = "listingId") Long listingId,
                                                                 @Validated @RequestBody
                                                                 EditListingDescriptionRequest editDescriptionRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingDescriptionResponse editListingDescriptionResponse = new EditListingDescriptionResponse();

      UpdateListingDescriptionRequest updateDescriptionRequest = createUpdateDescriptionRequest(editDescriptionRequest);

      ListingBean listingBean = listingService.updateListingDescriptions(listingId, ownerId, updateDescriptionRequest);

      editListingDescriptionResponse.setId(listingBean.getId());

      return editListingDescriptionResponse;
   }

   private UpdateListingDescriptionRequest createUpdateDescriptionRequest(EditListingDescriptionRequest descriptionRequest){
      UpdateListingDescriptionRequest updateListingDescriptionRequest = UpdateListingDescriptionRequest.builder()
              .name(descriptionRequest.getName())
              .description(descriptionRequest.getDescription())
              .tagLine(descriptionRequest.getTagLine())
              .tags(descriptionRequest.getTags())
              .language(descriptionRequest.getLanguage())
              .build();
      return updateListingDescriptionRequest;
   }
}
