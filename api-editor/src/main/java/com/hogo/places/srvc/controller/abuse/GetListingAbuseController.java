package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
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
@RequestMapping(path = "/v1/abuses", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetListingAbuseController extends AbstractController {

   private ListingAbuseService listingAbuseService;

   public GetListingAbuseController(ListingAbuseService listingAbuseService) {
      this.listingAbuseService = listingAbuseService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetListingAbuseResponse search(Locale locale,
                                               @RequestParam(name = "countryId", required = false)
                                                      @Pattern(regexp = "^[a-zA-Z0-9-_]*$", flags = Pattern.Flag.CANON_EQ,
                                                               message = "should be alphanumeric")
                                                               String countryId,
                                               @RequestParam(name = "cityId", required = false) Long cityId,
                                               @RequestParam(name = "status", required = false) ListingAbuseStatus status,
                                               @RequestParam(defaultValue = "0", name = "page") Integer page) {
      Language language = getLanguage(locale);
      Pageable pageable = PageRequest.of(page, SIZE);

      final String _country = (countryId == null || countryId.isEmpty()) ? null : countryId.toLowerCase();

      Page<ListingAbuseTo> listingAbuseToPage = listingAbuseService.search(language, _country, cityId, status, pageable);

      List<ListingAbuseTo> abuses = listingAbuseToPage.stream()
                                                      .toList();

      GetListingAbuseResponse getListingAbuseResponse = new GetListingAbuseResponse();
      getListingAbuseResponse.setTotalPages(listingAbuseToPage.getTotalPages());
      getListingAbuseResponse.setTotalItems(listingAbuseToPage.getTotalElements());
      getListingAbuseResponse.setAbuses(abuses);
      getListingAbuseResponse.setCurrentPage(listingAbuseToPage.getNumber());

      return getListingAbuseResponse;
   }

   @GetMapping(path = "/{abuseId}")
   @ResponseStatus(code = HttpStatus.OK)
   public ListingAbuseTo getAbuse(Locale locale,
                                  @PathVariable(name = "abuseId") Long abuseId){
      Language language = getLanguage(locale);

      return listingAbuseService.getAbuse(language, abuseId);
   }
}
