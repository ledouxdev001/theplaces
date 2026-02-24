package com.hogo.places.srvc.controller.listings;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.listings.Dto.AuthorInfoEditorDto;
import com.hogo.places.srvc.controller.listings.Dto.LightCategoryDto;
import com.hogo.places.srvc.controller.listings.Dto.ListingDescriptionDto;
import com.hogo.places.srvc.controller.listings.Dto.GetListingDetailsResponse;
import com.hogo.places.srvc.controller.listings.Dto.ListingDto;
import com.hogo.places.srvc.controller.listings.Dto.ListingFaqDescriptionDto;
import com.hogo.places.srvc.controller.listings.Dto.ListingFaqDto;
import com.hogo.places.srvc.controller.listings.Dto.ListingFeatureDto;
import com.hogo.places.srvc.controller.listings.Dto.OpenHoursDto;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationService;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.system.country.CityDescriptionBean;
import com.hogo.places.srvc.core.system.country.CityService;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserService;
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
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;

@RestController
@RequestMapping(path = "/v1/listings", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetListingController extends AbstractController {

   private ListingService listingService;
   private ListingCategoryService listingCategoryService;
   private CategoryService categoryService;
   private ListingImageService listingImageService;
   private CountryService countryService;
   private ListingPricingService listingPricingService;

   private ListingReviewService listingReviewService;
   private ListingLocationService listingLocationService;
   private CityService cityService;
   private UserService userService;

   public GetListingController(ListingService listingService, ListingCategoryService listingCategoryService,
                               CategoryService categoryService, ListingImageService listingImageService,
                               CountryService countryService, ListingPricingService listingPricingService,
                               ListingReviewService listingReviewService, ListingLocationService listingLocationService,
                               CityService cityService, UserService userService) {
      this.listingService = listingService;
      this.listingCategoryService = listingCategoryService;
      this.categoryService = categoryService;
      this.listingImageService = listingImageService;
      this.countryService = countryService;
      this.listingPricingService = listingPricingService;
      this.listingReviewService = listingReviewService;
      this.listingLocationService = listingLocationService;
      this.cityService = cityService;
      this.userService = userService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetListingResponse getListingsSearch(Locale locale,
                                                      @RequestParam(name = "countryId", required = false)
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
                                                      @RequestParam(name = "status", required = false) ListingStatus status,
                                                      @RequestParam(defaultValue = "0", name = "page") Integer page) {
      Language language = getLanguage(locale);
      Pageable pageable = PageRequest.of(page, SIZE);
      Long categoryId = null;

      if(categoryCode != null && !categoryCode.isEmpty()) {
         categoryId = categoryService.findCategoryByCode(categoryCode).getId() ;
      }

      final String _title = (title == null || title.isEmpty()) ? null : title.toLowerCase();
      final String _country = (countryId == null || countryId.isEmpty()) ? null : countryId.toLowerCase();

      Page<ListingBean> listingBeanPage = listingService.getListings(_country, _title , categoryId, cityId, status, pageable);

      List<ListingDto> listings = listingBeanPage.stream()
              .map(listingBean -> buildListingSearch(listingBean, language))
              .collect(Collectors.toList());

      GetListingResponse getListingResponse = new GetListingResponse();
      getListingResponse.setTotalPages(listingBeanPage.getTotalPages());
      getListingResponse.setTotalItems(listingBeanPage.getTotalElements());
      getListingResponse.setListings(listings);
      getListingResponse.setCurrentPage(listingBeanPage.getNumber());

      return getListingResponse;
   }

   @GetMapping(path = "/{listingId}")
   @ResponseStatus(HttpStatus.OK)
   public GetListingDetailsResponse getListingDetails(@PathVariable(value = "listingId") Long listingId, Locale locale) {

         GetListingDetailsResponse getListingDetailsResponse = new GetListingDetailsResponse();
         ListingBean listingBean = listingService.findListing(listingId);
         Language language = getLanguage(locale);

         getListingDetailsResponse.setId(listingId);
         getListingDetailsResponse.setStatus(listingBean.getStatus());
         getListingDetailsResponse.setAllTimeOpened(listingBean.isAllTimeOpened());

         getListingDetailsResponse.setPricing(buildListingPricing(listingId, listingPricingService));

         getListingDetailsResponse.setDescriptions(buildDescriptions(listingBean.getDescriptions()));

         getListingDetailsResponse.setFaqs(buildListingFaqs(listingBean.getFaqs()));

         List<ListingLocationBean> listingLocationBeans = listingBean.getLocations();
         getListingDetailsResponse.setLocations(buildListingLocation(countryService, listingLocationBeans));

         List<LightCategoryDto> categories = buildListingCategories(listingId, language, listingCategoryService,
                 categoryService);
         getListingDetailsResponse.setCategories(categories);

         getListingDetailsResponse.setOpenHours(buildOpenHourDto(listingBean.getOpenHours()));

         getListingDetailsResponse.setAuthorInfo(buildAuthorInfo(listingBean));

         List<ListingFeatureDto> features = listingBean.getFeatures()
                 .stream()
                 .map(f -> ListingFeatureDto.builder()
                         .featureId(f.getFeatureId())
                         .build())
                 .collect(Collectors.toList());
         getListingDetailsResponse.setFeatures(features);

         getListingDetailsResponse.setSocials(getSocials(listingBean));

         List<ListingGalleryImage> listingGalleryImages = listingImageService.getGalleryImages(listingId);
         listingGalleryImages.forEach(listingGalleryImage ->
                 listingGalleryImage.setImage(buildImage(listingId, listingGalleryImage.getId())));

         getListingDetailsResponse.setViews(listingBean.getViews());
         getListingDetailsResponse.setImages(listingGalleryImages);

         return getListingDetailsResponse;
   }

   private List<ListingDescriptionDto> buildDescriptions(Map<Language, ListingDescriptionBean> descriptions) {

      return descriptions.values()
              .stream()
              .map(d -> ListingDescriptionDto.builder()
                      .title(d.getName())
                      .language(d.getLanguage())
                      .description(d.getDescription())
                      .tagLine(d.getTagLine())
                      .tags(Arrays.stream(d.getTags()
                                      .split(","))
                              .collect(Collectors.toList()))
                      .build())
              .collect(Collectors.toList());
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

   private ListingDto buildListingSearch(ListingBean listingBean, Language language) {
      ListingDescriptionBean listingDescriptionBean = listingBean.getDescriptions().get(language);
      if (listingDescriptionBean == null){
          if(language == Language.EN){
              listingDescriptionBean = listingBean.getDescriptions().get(Language.FR);
          }
          if(language == Language.FR){
              listingDescriptionBean = listingBean.getDescriptions().get(Language.EN);
          }
      }
      ListingCategoryBean listingCategoryBean = listingCategoryService.getDefaultCategory(listingBean.getId());
      CategoryDescriptionBean categoryDescriptionBean = categoryService.
              findCategory(listingCategoryBean.getCategoryId()).get().getDescriptions().get(language);
      ListingLocationBean locationBean = listingLocationService.getDefaultLocation(listingBean.getId());
      CountryBean countryBean = countryService.findCountry(locationBean.getCountryId());
      CityDescriptionBean cityDescriptionBean = cityService.findById(locationBean.getCityId()).getDescriptions().get(language);

      ListingDto listingDto = ListingDto.builder()
              .id(listingBean.getId())
              .title(listingDescriptionBean.getName())
              .category(categoryDescriptionBean.getName())
              .country(language == Language.FR ? countryBean.getNameFr() : countryBean.getNameEn())
              .city(cityDescriptionBean.getName())
              .status(listingBean.getStatus())
              .views(listingBean.getViews() == null ? 0 : listingBean.getViews())
              .build();

      return listingDto;
   }


   private List<ListingFaqDto> buildListingFaqs(List<ListingFaqBean> listingFaqBeans) {

      return listingFaqBeans.stream()
              .map(listingFaqBean -> {
                 ListingFaqDto editListingFaqDto = new ListingFaqDto();
                 editListingFaqDto.setId(listingFaqBean.getId());
                 List<ListingFaqDescriptionDto> descriptions = listingFaqBean.getDescriptions()
                         .values()
                         .stream()
                         .map(d -> ListingFaqDescriptionDto.builder()
                                 .language(d.getLanguage())
                                 .question(d.getName())
                                 .answer(d.getDescription())
                                 .build())
                         .collect(Collectors.toList());
                 editListingFaqDto.setDescriptions(descriptions);
                 return editListingFaqDto;
              })
              .collect(Collectors.toList());
   }

   private AuthorInfoEditorDto buildAuthorInfo(ListingBean listingBean){
      AuthorInfoEditorDto authorInfoEditorDto = new AuthorInfoEditorDto();
      UserBean userBean = userService.findById(listingBean.getUserId()).orElse(null);
      if(userBean != null){
         authorInfoEditorDto.setAuthorId(listingBean.getUserId());
         authorInfoEditorDto.setFirstName(userBean.getFirstName());
         authorInfoEditorDto.setLastName(userBean.getLastName());
      }
      return authorInfoEditorDto;
   }
}
