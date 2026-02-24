package com.hogo.places.srvc.controller.user.abuse;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.abuse.UserAbuseTo;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Locale;

import static java.lang.Long.parseLong;

@RestController
@RequestMapping(path = "/v1/users/abuses", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetMyAbuseController extends AbstractController {
   private ListingAbuseService listingAbuseService;
   private SessionComponent sessionComponent;

   public GetMyAbuseController(ListingAbuseService listingAbuseService, SessionComponent sessionComponent) {
      this.listingAbuseService = listingAbuseService;
      this.sessionComponent = sessionComponent;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetUserAbusesResponse getUserAbuses(Locale locale){
      Long userId = parseLong(sessionComponent.getUser());
      GetUserAbusesResponse response = new GetUserAbusesResponse();
      if(userId != null){
         Language language = getLanguage(locale);
         List<UserAbuseTo> myAbuses = listingAbuseService.getUserAbuses(userId, language);
         response.setMyAbuses(myAbuses);
      }
      return response;
   }
}
