package com.hogo.places.srvc.controller.edit.social;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/socials", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingSocialController extends AbstractController {

   private SessionComponent sessionComponent;

   private ListingSocialService listingSocialService;

   public EditListingSocialController(SessionComponent sessionComponent,
                                      ListingSocialService listingSocialService) {
      this.sessionComponent = sessionComponent;
      this.listingSocialService = listingSocialService;
   }

   @PutMapping(path = "/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingSocialResponse edit(@PathVariable(value = "listingId") Long listingId,
                                      @Validated @RequestBody List<ListingSocialRequest> listingSocialRequestList) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingSocialResponse editListingSocialResponse = new EditListingSocialResponse();
      List<AddListingSocialRequest> addListingSocialRequests = listingSocialRequestList.stream()
                      .map(social -> AddListingSocialRequest.builder()
                              .mediaId(social.getMediaId())
                              .url(social.getUrl())
                              .build())
                              .collect(Collectors.toList());

      listingSocialService.update(listingId, ownerId, addListingSocialRequests);

      editListingSocialResponse.setSuccess(true);

      return editListingSocialResponse;
   }
}