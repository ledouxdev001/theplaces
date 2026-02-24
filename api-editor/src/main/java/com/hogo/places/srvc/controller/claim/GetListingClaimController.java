package com.hogo.places.srvc.controller.claim;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.claim.ListingClaimTo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.util.List;
import java.util.Locale;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;

@RestController
@RequestMapping(path = "/v1/claims", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetListingClaimController extends AbstractController {

   private ListingClaimService listingClaimService;

   public GetListingClaimController(ListingClaimService listingClaimService) {
      this.listingClaimService = listingClaimService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetListingClaimResponse search(Locale locale,
                                         @RequestParam(name = "countryId", required = false)
                                                      @Pattern(regexp = "^[a-zA-Z0-9-_]*$", flags = Pattern.Flag.CANON_EQ,
                                                               message = "should be alphanumeric")
                                                               String countryId,
                                         @RequestParam(name = "cityId", required = false) Long cityId,
                                         @RequestParam(name = "status", required = false) ListingClaimStatus status,
                                         @RequestParam(defaultValue = "0", name = "page") Integer page) {
      Language language = getLanguage(locale);
      Pageable pageable = PageRequest.of(page, SIZE);

      final String _country = (countryId == null || countryId.isEmpty()) ? null : countryId.toLowerCase();

      Page<ListingClaimTo> listingClaimToPage = listingClaimService.search(language, _country, cityId, status, pageable);

      List<ListingClaimTo> claims = listingClaimToPage.stream()
                                                      .toList();

      GetListingClaimResponse getListingClaimResponse = new GetListingClaimResponse();
      getListingClaimResponse.setTotalPages(listingClaimToPage.getTotalPages());
      getListingClaimResponse.setTotalItems(listingClaimToPage.getTotalElements());
      getListingClaimResponse.setClaims(claims);
      getListingClaimResponse.setCurrentPage(listingClaimToPage.getNumber());

      return getListingClaimResponse;
   }

   @GetMapping(path = "/{claimId}")
   @ResponseStatus(HttpStatus.OK)
   public ListingClaimTo get(@PathVariable("claimId") Long claimId, Locale locale) {
      Language language = getLanguage(locale);

      ListingClaimTo listingClaimTo = listingClaimService.get(claimId, language);
      return listingClaimTo;
   }
}
