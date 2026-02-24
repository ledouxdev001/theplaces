package com.hogo.places.srvc.controller.get;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.get.listing.search.GetListingsSearchResponse;
import com.hogo.places.srvc.controller.get.listing.search.ListingSearchDto;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqDescriptionBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourService;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.rating.ListingRatingService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserService;
import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;

@RestController
@RequestMapping(path = "/v1/listings", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class GetListingController extends AbstractController {

   private ListingService listingService;
   private ListingCategoryService listingCategoryService;
   private CategoryService categoryService;
   private ListingOpenHourService listingOpenHourService;
   private ListingImageService listingImageService;
   private CountryService countryService;
   private ListingPricingService listingPricingService;

   private SessionComponent sessionComponent;

   private ListingReviewService listingReviewService;
   private ListingFavouriteService listingFavouriteService;
   private UserImageService userImageService;
   private UserService userService;
   private ListingBadgeService listingBadgeService;
   private ListingRatingService listingRatingService;

   public GetListingController(ListingService listingService, ListingCategoryService listingCategoryService,
                               CategoryService categoryService, ListingOpenHourService listingOpenHourService,
                               ListingImageService listingImageService, CountryService countryService,
                               ListingPricingService listingPricingService, SessionComponent sessionComponent,
                               ListingReviewService listingReviewService, ListingFavouriteService listingFavouriteService, ListingBadgeService listingBadgeService, ListingRatingService listingRatingService,
                               UserService userService, UserImageService userImageService) {
      this.listingService = listingService;
      this.listingCategoryService = listingCategoryService;
      this.categoryService = categoryService;
      this.listingOpenHourService = listingOpenHourService;
      this.listingImageService = listingImageService;
      this.countryService = countryService;
      this.listingPricingService = listingPricingService;
      this.sessionComponent = sessionComponent;
      this.listingReviewService = listingReviewService;
      this.listingFavouriteService = listingFavouriteService;
      this.userImageService = userImageService;
      this.userService = userService;
      this.listingBadgeService = listingBadgeService;
      this.listingRatingService = listingRatingService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetListingsSearchResponse getListingsSearch(Locale locale,
                                                      @RequestParam(name = "countryId")
                                                         @Pattern(regexp = "^[a-zA-Z0-9-_]*$", flags = Pattern.Flag.CANON_EQ,
                                                                 message = "should be alphanumeric")
                                                               String countryId,
                                                      @RequestParam(name = "title", required = false)
                                                         @Pattern(regexp = "^[a-zA-Z0-9\\s]*$", flags = Pattern.Flag.CANON_EQ,
                                                                 message = "should be alphanumeric")
                                                               String title,
                                                      @RequestParam(name = "categoryCode", required = false)
                                                         @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ,
                                                                 message = "should be alphanumeric") String categoryCode,
                                                      @RequestParam(name = "cityId", required = false) Long cityId,
                                                      @RequestParam(name = "actionTime", required = false)
                                                         @Pattern(regexp = "^[a-zA-Z0-9-:]*$", flags = Pattern.Flag.CANON_EQ,
                                                              message = "should be alphanumeric")String actionTime,
                                                      @RequestParam(defaultValue = "0", name = "page") Integer page,
                                                      @RequestParam(name = "type", required = false) String type,
                                                      @RequestParam(defaultValue = "name,asc", name = "sort") String[] sort,
                                                      @RequestParam(name = "minPrice", required = false) BigDecimal minPrice,
                                                      @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
                                                      @RequestParam(name= "opCl", required = false) String opCl,
                                                      @RequestParam(name = "features", required = false) Set<String> features,
                                                      @RequestParam(name = "ratings", required = false) Set<BigDecimal> ratings) {
      Language language = getLanguage(locale);
      int _size = type != null && (type == "similar" || type == "popular") ? 10 : SIZE;
      Pageable pageable = PageRequest.of(page, _size, Sort.by(Sort.Direction.fromString(sort[1]), sort[0]));
      Long categoryId = null;

      if(categoryCode != null && !categoryCode.isEmpty()) {
         categoryId = categoryService.findCategoryByCode(categoryCode).getId() ;
      }

      final String _title = (title == null || title.isEmpty()) ? null : title.toLowerCase();
      final Set<String> _features = (features == null || features.isEmpty()) ? null : features;
      final Set<BigDecimal> _ratings = (ratings == null || ratings.isEmpty()) ? null: ratings;
      final Boolean _opCl = (opCl == null || !opCl.equalsIgnoreCase("open")) ? null : true;

      LocalDateTime dateTime = LocalDateTime.parse(actionTime, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
      String day = dateTime.toLocalDate().getDayOfWeek().name();
      String time = dateTime.toLocalTime().format( DateTimeFormatter.ofPattern("HH:mm"));

       Page<ListingBean> listingBeanPage = listingService.getAdvanceSearch(language, countryId, minPrice,
              maxPrice,_title , categoryId,
              cityId, _features, _ratings, _opCl, DayType.parse(day), time,  pageable);

      Set<ListingSearchDto> listings = listingBeanPage.stream()
              .map(listingBean -> buildListingSearch(listingBean, language, actionTime))
              .collect(Collectors.toSet());

      GetListingsSearchResponse getListingsSearchResponse = new GetListingsSearchResponse();
      getListingsSearchResponse.setTotalPages(listingBeanPage.getTotalPages());
      getListingsSearchResponse.setTotalItems(listingBeanPage.getTotalElements());
      getListingsSearchResponse.setListings(listings);
      getListingsSearchResponse.setCurrentPage(listingBeanPage.getNumber());

      return getListingsSearchResponse;
   }

   @GetMapping(path = "/{listingId}")
   @ResponseStatus(HttpStatus.OK)
   public ListingDto get(@PathVariable(value = "listingId") Long listingId,
                         Locale locale,
                         @RequestParam(name = "actionTime", required = false)
                            @Pattern(regexp = "^[a-zA-Z0-9-:]*$", flags = Pattern.Flag.CANON_EQ,
                                    message = "should be alphanumeric")
                            String actionTime) {

      Language language = getLanguage(locale);

      ListingBean listingBean = listingService.findListing(listingId);

      Long views = listingBean.getViews();
      listingService.saveView(listingId, views == null ? 0L : views);

      ListingDto listingDto = buildListingDto(listingBean, language);

      List<LightCategoryDto> categories = buildListingCategories(listingId, language, listingCategoryService,
              categoryService);
      listingDto.setCategories(categories);

      listingDto.setOpenHours(buildOpenHourDto(listingBean.getOpenHours()));

      listingDto.setSocials(getSocials(listingBean));

      listingDto.setOpCl(listingBean.isAllTimeOpened()? "open" : buildOpCl(listingId, actionTime));

      listingDto.setViews(views);

      List<ListingGalleryImage> listingGalleryImages = listingImageService.getGalleryImages(listingId);
      listingGalleryImages.forEach(listingGalleryImage ->
                      listingGalleryImage.setImage(buildImage(listingId, listingGalleryImage.getId())));
      listingDto.setImages(listingGalleryImages);

      return listingDto;
   }

   private List<OpenHoursDto> buildOpenHourDto(Map<DayType, ListingOpenHourBean> openHours) {
      return openHours.values()
              .stream()
              .map(oh -> OpenHoursDto.builder()
                      .id(oh.getId())
                      .day(oh.getDays())
                      .closed(oh.isClosed())
                      .openingHour(oh.getOpeningHour())
                      .closingHour(oh.getClosingHour())
                      .build())
              .collect(Collectors.toList());
   }

   private ListingSearchDto buildListingSearch(ListingBean listingBean, Language language, String actionTime) {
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
      String opCl = buildOpCl(listingBean.getId(), actionTime);
      BigDecimal rating = listingReviewService.getRatingByListingId(listingBean.getId());
      String userId = sessionComponent.getUser();
      boolean isFavourite = false;
      boolean isOwner = false;
      if(userId != null) {
         Long lUserId = Long.valueOf(userId);
         isOwner = lUserId == listingBean.getUserId();
         isFavourite = listingFavouriteService.findByListingIdAndUserId(listingBean.getId(), lUserId)
                                              .isPresent();
      }

      AuthorInfoDto authorInfoDto = new AuthorInfoDto();
      UserBean userBean = userService.findById(listingBean.getUserId()).get();
      UserImageBean userImageBean = userImageService.findProfilePicture(listingBean.getUserId());
      authorInfoDto.setLastName(userBean.getLastName());
      authorInfoDto.setFirstName(userBean.getFirstName());
      authorInfoDto.setImage(userImageBean == null ? null : buildProfileImage(userImageBean.getUserId(), userImageBean.getId()));

      Long listingId = listingBean.getId();

      ListingSearchDto listingSearchDto = ListingSearchDto.builder()
              .id(listingId)
              .title(listingDescriptionBean.getName())
              .badges(buildListingBadgeDto(listingBadgeService, listingRatingService, listingBean))
              .price(listingBean.getPrice())
              .pricing(buildListingPricing(listingId, listingPricingService))
              .views(listingBean.getViews() == null ? 0L : listingBean.getViews())
              .opCl(opCl)
              .rating(rating)
              .favourite(isFavourite)
              .categories(buildListingCategories(listingBean.getId(), language, listingCategoryService,
                      categoryService))
              .locations(buildListingLocation(countryService, listingBean.getLocations()))
              .createdAt(listingBean.getCreationDate())
              .image(buildImage(listingId, imageId))
              .authorInfo(authorInfoDto)
              .myListing(isOwner)
              .build();
      return listingSearchDto;
   }

   private String buildOpCl(Long listingId, String actionTime) {
      LocalDateTime dateTime = LocalDateTime.parse(actionTime, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
      String day = dateTime.toLocalDate().getDayOfWeek().name();
      String time = dateTime.toLocalTime().format( DateTimeFormatter.ofPattern("HH:mm"));
      ListingBean listingBean = listingService.getOpCl(DayType.parse(day), time, listingId);
      if(listingBean == null) {
         return "close";
      }
      return "open";
   }

   private ListingDto buildListingDto(ListingBean listingBean, Language language) {
      Long listingId = listingBean.getId();
      ListingDescriptionBean listingDescriptionBean = listingBean.getDescriptions().get(language);
      if (listingDescriptionBean == null && language == Language.EN){
         listingDescriptionBean = listingBean.getDescriptions().get(Language.FR);
      }
      Optional<ListingImageBean> listingImageBeanOptional = listingImageService.findDefaultImage(listingBean.getId());
      Long imageId = listingImageBeanOptional.isPresent() ? listingImageBeanOptional.get()
              .getId() : null;
      BigDecimal rating = listingReviewService.getRatingByListingId(listingId);

      List<String> tags = Arrays.stream(listingDescriptionBean.getTags()
                                .split(","))
                                .collect(Collectors.toList());

      List<ListingFeatureDto> features = listingBean.getFeatures()
              .stream()
              .map(f -> ListingFeatureDto.builder()
                      .featureId(f.getFeatureId())
                      .build())
              .collect(Collectors.toList());

      List<ListingLocationDto> locations = buildListingLocation(countryService, listingBean.getLocations());

      List<ListingFaqDto> faqs = listingBean.getFaqs()
              .stream()
              .map(faq -> buildListingFaqDto(faq, language))
              .collect(Collectors.toList());

      Long reviewCount = listingReviewService.count(listingId);

      Long userId;
      if(sessionComponent.getUser() != null){
         userId = Long.parseLong(sessionComponent.getUser());
      }else{
         userId = null;
      }
      Boolean isFavourite = false;
      if(userId != null) {
         isFavourite = listingFavouriteService.findByListingIdAndUserId(listingBean.getId(), Long.valueOf(userId))
                 .isPresent();
      }

      return ListingDto.builder()
              .id(listingBean.getId())
              .myListing(userId == null ? false : userId == listingBean.getUserId())
              .badges(buildListingBadgeDto(listingBadgeService, listingRatingService, listingBean))
              .title(listingDescriptionBean.getName())
              .image(buildImage(listingId, imageId))
              .rating(rating)
              .description(listingDescriptionBean.getDescription())
              .tagLine(listingDescriptionBean.getTagLine())
              .tags(tags)
              .allTimeOpened(listingBean.isAllTimeOpened())
              .pricing(buildListingPricing(listingId, listingPricingService))
              .features(features)
              .locations(locations)
              .faqs(faqs)
              .reviewCount(reviewCount)
              .favourite(isFavourite)
              .build();
   }

   private ListingFaqDto buildListingFaqDto(ListingFaqBean faq, Language language) {
      ListingFaqDescriptionBean listingFaqDescriptionBean = faq.getDescriptions()
              .get(language);
      return ListingFaqDto.builder()
              .id(listingFaqDescriptionBean.getId())
              .question(listingFaqDescriptionBean.getName())
              .answer(listingFaqDescriptionBean.getDescription())
              .build();
   }
}
