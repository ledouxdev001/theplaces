package com.hogo.places.srvc.controller.edit.category;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping(path = "/v1/listings/{listingId}/categories", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingCategoryController extends AbstractController {

   private ListingCategoryService listingCategoryService;
   private SessionComponent sessionComponent;


   public EditListingCategoryController(ListingCategoryService listingCategoryService, SessionComponent sessionComponent) {
      this.listingCategoryService = listingCategoryService;
      this.sessionComponent = sessionComponent;
   }


   @PutMapping(path = "/")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingCategoryResponse save(@PathVariable(value = "listingId") Long listingId,
                                                            @Validated @RequestBody EditListingCategoryRequest editListingCategoryRequest) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);
      EditListingCategoryResponse editListingCategoryResponse = new EditListingCategoryResponse();

      Set<Long> categoryIds = new HashSet<>(editListingCategoryRequest.getCategories());
      listingCategoryService.save(listingId, ownerId, categoryIds);

      editListingCategoryResponse.setSuccess(true);

      return editListingCategoryResponse;
   }

   @PutMapping(path = "/{categoryId}/default")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public EditListingCategoryResponse setAsDefault(@PathVariable(value = "listingId") Long listingId,
                                                   @PathVariable(value = "categoryId") Long categoryId){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);
      EditListingCategoryResponse editListingCategoryResponse = new EditListingCategoryResponse();

      ListingCategoryBean listingCategoryBean = listingCategoryService.setAsDefault(listingId, ownerId, categoryId);

      if(listingCategoryBean != null) {
         editListingCategoryResponse.setSuccess(true);
      }

      return editListingCategoryResponse;
   }

   @DeleteMapping(path = "/{categoryId}/")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(value = "listingId") Long listingId,
                      @PathVariable(value = "categoryId") Long categoryId) {
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);

      listingCategoryService.delete(listingId, ownerId, categoryId);
   }
}
