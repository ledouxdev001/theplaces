package com.hogo.places.srvc.controller.edit.faq;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqService;
import com.hogo.places.srvc.core.listing.faq.UpdateListingFaqDescriptionRequest;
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

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/faqs", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingFaqController extends AbstractController {

   private SessionComponent sessionComponent;

   private ListingFaqService listingFaqService;

   public EditListingFaqController(SessionComponent sessionComponent, ListingFaqService listingFaqService) {
      this.sessionComponent = sessionComponent;
      this.listingFaqService = listingFaqService;
   }

   @PostMapping(path = "/")
   @ResponseStatus(HttpStatus.CREATED)
   public EditListingFaqResponse create(@PathVariable(value = "listingId") Long listingId,
                                                @Validated @RequestBody EditListingFaqRequest editListingFaqRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      EditListingFaqResponse editListingFaqResponse = new EditListingFaqResponse();
      List<UpdateListingFaqDescriptionRequest> faqDescriptionRequestList = updateFaqDescription(editListingFaqRequest
              .getFaqDescriptions());

      ListingFaqBean listingFaqBean = listingFaqService.createFaq(listingId, ownerId, faqDescriptionRequestList);
      editListingFaqResponse.setId(listingFaqBean.getId());

      return editListingFaqResponse;
   }

   @PutMapping(path = "/{faqId}/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingFaqResponse editFaq(@PathVariable(value = "listingId") Long listingId,
                                         @PathVariable(name = "faqId", required = false) Long faqId,
                                         @Validated @RequestBody EditListingFaqRequest editListingFaqRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }

      Long ownerId = Long.parseLong(userId);

      EditListingFaqResponse editListingFaqResponse = new EditListingFaqResponse();
      List<UpdateListingFaqDescriptionRequest> faqDescriptionRequestList = updateFaqDescription(editListingFaqRequest
              .getFaqDescriptions());

      ListingFaqBean listingFaqBean = listingFaqService.saveFaq(listingId, ownerId, faqId, faqDescriptionRequestList);
      editListingFaqResponse.setId(listingFaqBean.getId());

      return editListingFaqResponse;
   }

   @DeleteMapping(path = "/{faqId}/")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void deleteFaq(@PathVariable(name = "listingId") Long listingId,
                                   @PathVariable(name = "faqId") Long faqId) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long owner = Long.parseLong(userId);

      listingFaqService.deleteFaq(listingId, faqId, owner);
   }

   private List<UpdateListingFaqDescriptionRequest> updateFaqDescription(List<EditListingFaqDescriptionRequest>
                                                                                 faqDescriptionRequests){
      List<UpdateListingFaqDescriptionRequest> descriptionRequestList = faqDescriptionRequests
              .stream()
              .map(faq -> UpdateListingFaqDescriptionRequest.builder()
                      .question(faq.getQuestion())
                      .answer(faq.getAnswer())
                      .language(faq.getLanguage())
                      .build()
              )
              .collect(Collectors.toList());

      return descriptionRequestList;
   }
}