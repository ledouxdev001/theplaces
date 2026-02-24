package com.hogo.places.srvc.controller.favourite;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/v1/listings/{id}/favourites", produces = MediaType.APPLICATION_JSON_VALUE)
public class ListingFavouriteController {
   private ListingFavouriteService listingFavoriteService;
   private SessionComponent sessionComponent;

   public ListingFavouriteController(ListingFavouriteService listingFavoriteService, SessionComponent sessionComponent) {
      this.listingFavoriteService = listingFavoriteService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping("")
   @ResponseStatus(code = HttpStatus.CREATED)
   public CreateListingFavouriteResponse create(@PathVariable(name = "id") Long listingId) {
      String userId = sessionComponent.getUser();
      CreateListingFavouriteResponse createListingFavouriteResponse = new CreateListingFavouriteResponse();

      if(userId != null) {
         ListingFavouriteBean listingFavouriteBean = listingFavoriteService.create(Long.parseLong(userId), listingId);
         createListingFavouriteResponse.setListingId(listingFavouriteBean.getListingId());
      }
      return createListingFavouriteResponse;
   }

   @DeleteMapping("")
   @ResponseStatus(code = HttpStatus.NO_CONTENT)
   public void remove(@PathVariable(name = "id") Long listingId) {

      String userId = sessionComponent.getUser();
      if(userId  != null) {
         listingFavoriteService.remove(Long.parseLong(userId), listingId);
      }
   }
}