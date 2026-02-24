package com.hogo.places.srvc.controller.user.claim;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.claim.UserClaimTo;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static java.lang.Long.parseLong;

@RestController
@RequestMapping(path = "/v1/users/claims", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetMyClaimController extends AbstractController {
   private ListingClaimService listingClaimService;
   private SessionComponent sessionComponent;

   public GetMyClaimController(ListingClaimService listingClaimService, SessionComponent sessionComponent) {
      this.listingClaimService = listingClaimService;
      this.sessionComponent = sessionComponent;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetUserClaimsResponse getUserClaims(Locale locale,
                                              @RequestParam(name = "status", required = false)
                                              @Pattern(regexp = "^[a-z]{0,6}$", flags = Pattern.Flag.CANON_EQ,
                                                      message = "should be null or closed") String status){
      String userId = sessionComponent.getUser();
      GetUserClaimsResponse response = new GetUserClaimsResponse();
      if(userId == null){
         throw new UnAuthorizedResourceAccess(null, parseLong(userId));
      }
      Language language = getLanguage(locale);
      ListingClaimStatus claimStatus = status.isEmpty() || status == null ? null : ListingClaimStatus.CLOSED;
      List<UserClaimTo> mySortedClaims = listingClaimService.getUserClaims(parseLong(userId), language, claimStatus)
              .stream()
              .sorted(Comparator.comparing(UserClaimTo::getCreate, Comparator.reverseOrder()))
              .collect(Collectors.toList());
      response.setMyClaims(mySortedClaims);
      return response;
   }
}
