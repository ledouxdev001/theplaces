package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.abuse.AddListingAbuseRequest;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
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
@RequestMapping(path = "/v1/listings/{listingId}/abuses", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListingAbuseController extends AbstractController {
   private ListingAbuseService listingAbuseService;
   private SessionComponent sessionComponent;

   public ListingAbuseController(ListingAbuseService listingAbuseService, SessionComponent sessionComponent) {
      this.listingAbuseService = listingAbuseService;
      this.sessionComponent = sessionComponent;
   }

   @Transactional
   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public CreateListingAbuseResponse create(@Validated @RequestBody CreateListingAbuseRequest createListingAbuseRequest,
                                            @PathVariable Long listingId) {
      String userId = sessionComponent.getUser();
      CreateListingAbuseResponse createListingAbuseResponse = new CreateListingAbuseResponse();

      if(userId != null) {
         AddListingAbuseRequest addListingAbuseRequest = AddListingAbuseRequest.builder()
                 .listingId(listingId)
                 .message(createListingAbuseRequest.getMessage())
                 .userId(Long.parseLong(userId))
                 .build();

         ListingAbuseBean listingAbuseBean = listingAbuseService.create(addListingAbuseRequest);

         //prepare response
         createListingAbuseResponse.setId(listingAbuseBean.getId());
      }

      return createListingAbuseResponse;
   }

   @DeleteMapping(path = "/{abuseId}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void deleteAbuse(@PathVariable("listingId") Long listingId, @PathVariable("abuseId") Long abuseId){
      String userId = sessionComponent.getUser();
      if(userId != null){
         ListingAbuseBean abuseBean = listingAbuseService.findAbuse(abuseId);
         if (abuseBean != null && Long.parseLong(userId) == abuseBean.getAuthorId()) {
            listingAbuseService.delete(listingId, abuseId);
         }
      }
   }
}
