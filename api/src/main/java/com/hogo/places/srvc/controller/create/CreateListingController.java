package com.hogo.places.srvc.controller.create;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.create.location.ListingLocationRequest;
import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.location.AddListingLocationRequest;
import com.hogo.places.srvc.core.listing.AddListingRequest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import org.hibernate.validator.constraints.Length;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/listings", produces = MediaType.APPLICATION_JSON_VALUE)
public class CreateListingController extends AbstractController {
   private ListingService listingService;
   private SessionComponent sessionComponent;

   public CreateListingController(ListingService listingService, SessionComponent sessionComponent) {
      this.listingService = listingService;
      this.sessionComponent = sessionComponent;
   }

   @Transactional
   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public CreateListingResponse create(@Validated @RequestBody CreateListingRequest createListingRequest,
                                       Locale locale) {

      Language language = getLanguage(locale);
      String userId = sessionComponent.getUser();
      CreateListingResponse createListingResponse = new CreateListingResponse();
      createListingResponse.setDataRecaptchaExist(false);

      if(userId != null && !createListingRequest.getReCaptcha().isEmpty()) {
         AddListingRequest addListingRequest = addListingRequest(createListingRequest, language);
         addListingRequest.setUserId(Long.parseLong(userId));

         //listing locations
         AddListingLocationRequest addListingLocationRequest = createAddListingLocation(createListingRequest);

         //listing socials
         List<AddListingSocialRequest> addSocials = new ArrayList<>();
         Optional<ListingSocialRequest> socials = createListingRequest.getSocials().stream().findFirst();
         if(socials.isPresent() && !socials.get().getMediaId().isBlank() && !socials.get().getUrl().isBlank()){
                 addSocials = createListingRequest.getSocials()
                         .stream()
                         .map(s -> AddListingSocialRequest.builder()
                                 .url(s.getUrl())
                                 .mediaId(s.getMediaId())
                                 .build()
                         )
                         .collect(Collectors.toList());
         }

         ListingBean listingBean = listingService.create(addListingRequest, addListingLocationRequest, addSocials);

         //prepare response
         createListingResponse.setId(listingBean.getId());
         createListingResponse.setDataRecaptchaExist(true);
      }

      return createListingResponse;
   }

   @GetMapping(path = "/verifyTitle/")
   @ResponseStatus(HttpStatus.OK)
   public VerifyUniqueTitleResponse verifyTitle(@RequestParam(name = "title")
                                                @Pattern(regexp = "^[a-zA-Z0-9\\s]*$", flags = Pattern.Flag.CANON_EQ,
                                                        message = "should be alphanumeric")
                                                @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
                                                String title) {
      String userId = sessionComponent.getUser();
      VerifyUniqueTitleResponse verifyUniqueTitleResponse = new VerifyUniqueTitleResponse();
      if(userId != null) {
            boolean alreadyExist = listingService.checkIfTitleAlreadyExist(title);
            verifyUniqueTitleResponse.setAlreadyExist(alreadyExist);
      }
      return verifyUniqueTitleResponse;
   }

   private AddListingRequest addListingRequest(CreateListingRequest createListingRequest, Language language) {
      AddListingRequest addListingRequest = new AddListingRequest();
      addListingRequest.setDescription(createListingRequest.getDescription());
      addListingRequest.setLanguage(language);
      addListingRequest.setEmailAddress(createListingRequest.getEmailAddress());
      addListingRequest.setTagline(createListingRequest.getTagLine());
      addListingRequest.setTags(createListingRequest.getTags());
      addListingRequest.setPrice(createListingRequest.getPrice());
      addListingRequest.setName(createListingRequest.getName());
      addListingRequest.setAgreed(createListingRequest.isAgreed());
      addListingRequest.setCategoryId(createListingRequest.getCategoryId());

      return addListingRequest;
   }

   private AddListingLocationRequest createAddListingLocation(CreateListingRequest listingRequest) {
      AddListingLocationRequest listingLocationRequest = new AddListingLocationRequest();
      listingLocationRequest.setCountryId(listingRequest.getLocation().getCountryId());
      listingLocationRequest.setStateId(listingRequest.getLocation().getStateId());
      listingLocationRequest.setCityId(listingRequest.getLocation().getCityId());
      listingLocationRequest.setFullAddress(listingRequest.getLocation().getFullAddress());
      listingLocationRequest.setPhoneNumber(listingRequest.getLocation().getPhoneNumber());
      listingLocationRequest.setWebsite(listingRequest.getLocation().getWebsite());
      listingLocationRequest.setEmailAddress(listingRequest.getEmailAddress());
      listingLocationRequest.setHidden(listingRequest.getLocation().isHidden());
      return listingLocationRequest;
   }
}
