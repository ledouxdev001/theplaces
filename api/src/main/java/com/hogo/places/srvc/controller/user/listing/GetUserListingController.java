package com.hogo.places.srvc.controller.user.listing;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;
import static com.hogo.places.srvc.config.JacksonConfig.USER_LISTING_SIZE;

@RestController
@RequestMapping(path = "/v1/users/listings", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetUserListingController extends AbstractController {

   private ListingService listingService;
   private ListingImageService listingImageService;

   private SessionComponent sessionComponent;
   private ListingReviewService listingReviewService;
   private ListingRatingService listingRatingService;
   private ListingBadgeService  listingBadgeService;

   public GetUserListingController(ListingService listingService, ListingImageService listingImageService,
                                   SessionComponent sessionComponent, ListingReviewService listingReviewService, ListingRatingService listingRatingService, ListingBadgeService listingBadgeService) {
      this.listingService = listingService;
      this.listingImageService = listingImageService;
      this.sessionComponent = sessionComponent;
      this.listingReviewService = listingReviewService;
      this.listingRatingService = listingRatingService;
      this.listingBadgeService = listingBadgeService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetUserListingResponse get(Locale locale,
                                     @RequestParam(name = "title", required = false)
                                     @Pattern(regexp = "^[a-zA-Z0-9\\s]*$", flags = Pattern.Flag.CANON_EQ,
                                             message = "should be alphanumeric")
                                     String title,
                                     @RequestParam(name = "status", required = false) ListingStatus status,
                                     @RequestParam(defaultValue = "0", name = "page") Integer page) {
      Language language = getLanguage(locale);
      Pageable pageable = PageRequest.of(page, USER_LISTING_SIZE);
      String userId = sessionComponent.getUser();
      if(userId != null) {
         Page<ListingBean> listingBeanPage = listingService.getUserListing(Long.parseLong(userId), title, status, pageable);
         List<UserListingDto> listings = listingBeanPage
                   .stream()
                   .map(listingBean -> buildUserListing(listingBean, language))
                   .collect(Collectors.toList());

         return GetUserListingResponse.builder()
                 .currentPage(listingBeanPage.getNumber())
                 .totalItems(listingBeanPage.getTotalElements())
                 .totalPages(listingBeanPage.getTotalPages())
                 .listings(listings)
                 .build();
      }

      return GetUserListingResponse.builder()
              .listings(new ArrayList<>())
              .build();
   }

   private UserListingDto buildUserListing(ListingBean listingBean, Language language) {
      ListingDescriptionBean listingDescriptionBean = listingBean.getDescriptions().get(language);
      if (listingDescriptionBean == null){
         if(language == Language.EN){
            listingDescriptionBean = listingBean.getDescriptions().get(Language.FR);
         }
         if(language == Language.FR){
            listingDescriptionBean = listingBean.getDescriptions().get(Language.EN);
         }
      }
      Optional<ListingImageBean> listingImageBeanOptional = listingImageService.findDefaultImage(listingBean.getId());
      Long imageId = listingImageBeanOptional.isPresent() ? listingImageBeanOptional.get()
              .getId() : null;
      BigDecimal rating = listingReviewService.getRatingByListingId (listingBean.getId());

      Long listingId = listingBean.getId();

      return UserListingDto.builder()
              .id(listingId)
              .badges(buildListingBadgeDto(listingBadgeService, listingRatingService, listingBean))
              .title(listingDescriptionBean.getName())
              .image(buildImage(listingId, imageId))
              .status(listingBean.getStatus())
              .rating(rating)
              .publicationDate(listingBean.getPublicationDate())
              .build();
   }
}
