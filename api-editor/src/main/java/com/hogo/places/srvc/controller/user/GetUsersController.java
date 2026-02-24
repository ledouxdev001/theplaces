package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.get.GetFullUserDto;
import com.hogo.places.srvc.controller.user.get.GetUsersResponse;
import com.hogo.places.srvc.controller.user.get.UserDto;
import com.hogo.places.srvc.controller.user.get.UserListingsDto;
import com.hogo.places.srvc.controller.user.validator.ValidNameValue;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityService;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateService;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserLocalizationBean;
import com.hogo.places.srvc.core.user.UserLocalizationService;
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

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE_USER;

@RestController
@Validated
@RequestMapping(value = "/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetUsersController extends AbstractController {
   private UserService userService;
   private UserLocalizationService userLocalizationService;
   private ListingService listingService;
   private ListingImageService listingImageService;
   private ListingReviewService listingReviewService;
   private ListingBadgeService listingBadgeService;
   private ListingRatingService listingRatingService;
   private CategoryService categoryService;
   private ListingCategoryService listingCategoryService;
   private UserImageService userImageService;
   private CountryService countryService;
   private CountryStateService countryStateService;
   private CityService cityService;

   public GetUsersController(UserService userService, UserLocalizationService userLocalizationService,
                             ListingService listingService, ListingImageService listingImageService,
                             ListingReviewService listingReviewService, ListingBadgeService listingBadgeService,
                             ListingRatingService listingRatingService,
                             CategoryService categoryService, ListingCategoryService listingCategoryService,
                             UserImageService userImageService, CountryService countryService,
                             CountryStateService countryStateService, CityService cityService) {
      this.userService = userService;
      this.userLocalizationService = userLocalizationService;
      this.listingService = listingService;
      this.listingImageService = listingImageService;
      this.listingReviewService = listingReviewService;
      this.listingBadgeService = listingBadgeService;
      this.listingRatingService = listingRatingService;
      this.categoryService = categoryService;
      this.listingCategoryService = listingCategoryService;
      this.userImageService = userImageService;
      this.countryService = countryService;
      this.countryStateService = countryStateService;
      this.cityService = cityService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetUsersResponse getUsers(Locale locale,
                                    @RequestParam(name = "name", required = false) @ValidNameValue String name,
                                    @RequestParam(defaultValue = "0", name = "page") Integer page,
                                    @RequestParam(defaultValue = "firstName,asc", name = "sort") String[] sort
                                    ) {

      Language language = getLanguage(locale);
      Pageable pageable = PageRequest.of(page, SIZE_USER, Sort.by(Sort.Direction.fromString(sort[1]), sort[0]));
      GetUsersResponse response = new GetUsersResponse();

       name = (name == null || name.isEmpty()) ? null : name.replace(" ", "").toLowerCase();

      Page<UserBean> userBeansPage = userService.getAllResearchedUsers(name, pageable);

      List<UserDto> users = userBeansPage.stream()
              .map(user -> buildUserDto(user, language))
              .collect(Collectors.toList());

      response.setUsers(users);
      response.setCurrentPage(userBeansPage.getNumber());
      response.setTotalItems(userBeansPage.getTotalElements());
      response.setTotalPages(userBeansPage.getTotalPages());

      return response;
   }

   @GetMapping(path = "/{userId}")
   @ResponseStatus(HttpStatus.OK)
   public GetFullUserDto getUser(@Validated @PathVariable("userId") Long userId, Locale locale) {
      Language language = getLanguage(locale);

      Optional<UserBean> optional = userService.findById(userId);
      if(optional.isPresent()){
         UserLocalizationBean localizationBean = userLocalizationService.getUserLocation(userId);
         UserBean userBean = optional.get();

         CountryBean countryBean = null;
         CountryStateBean countryStateBean = null;
         CityBean cityBean = null;

         UserImageBean userImageBean = userImageService.findProfilePicture(userBean.getId());

         if(localizationBean != null){
            countryBean = countryService.findCountry(localizationBean.getCountryId());
            countryStateBean = countryStateService.findState(localizationBean.getStateId()).get();
            cityBean = cityService.findCity(localizationBean.getCityId()).get();
         }

         return GetFullUserDto.builder()
                 .id(userBean.getId())
                 .profileImage(userImageBean != null ? buildProfileImage(userImageBean.getId()) : null)
                 .firstName(userBean.getFirstName())
                 .lastName(userBean.getLastName())
                 .hashPassword(userBean.getHashPassword())
                 .language(userBean.getLanguage())
                 .phoneNumber(userBean.getPhoneNumber())
                 .emailAddress(userBean.getEmailAddress())
                 .country(countryBean != null ? getCountryName(countryBean, language) : null)
                 .state(countryStateBean != null ? getStateName(countryStateBean, language) : null)
                 .city(cityBean != null ? getCityName(cityBean, language) : "")
                 .listings(buildUserListingDto(userId, language))
                 .enabled(userBean.isEnabled())
                 .build();
      }
      return null;
   }

   private UserDto buildUserDto(UserBean userBean, Language language){
      CountryBean countryBean = null;
      CountryStateBean countryStateBean = null;
      CityBean cityBean = null;
      UserLocalizationBean localizationBean = userLocalizationService.getUserLocation(userBean.getId());
      UserImageBean userImageBean = userImageService.findProfilePicture(userBean.getId());

      if(localizationBean != null){
         countryBean = countryService.findCountry(localizationBean.getCountryId());
         countryStateBean = countryStateService.findState(localizationBean.getStateId()).get();
         cityBean = cityService.findCity(localizationBean.getCityId()).get();
      }
      return  UserDto.builder()
              .id(userBean.getId())
              .profileImage(userImageBean != null ? buildProfileImage(userImageBean.getId()) : null)
              .emailAddress(userBean.getEmailAddress())
              .firstName(userBean.getFirstName())
              .lastName(userBean.getLastName())
              .password(userBean.getHashPassword())
              .language(userBean.getLanguage())
              .phoneNumber(userBean.getPhoneNumber())
              .country(countryBean != null ? getCountryName(countryBean, language) : null)
              .state(countryStateBean != null ? getStateName(countryStateBean, language) : null)
              .city(cityBean != null ? getCityName(cityBean, language) : null)
              .enabled(userBean.isEnabled())
              .build();
   }

   private List<UserListingsDto> buildUserListingDto(Long userId, Language language){
      Optional<UserBean> optional = userService.findById(userId);

      return listingService.findByUserId(userId)
              .stream()
              .map(listingBean -> buildUserListing(listingBean, language))
              .sorted(Comparator.nullsLast(Comparator.comparing(UserListingsDto::getCreationDate)))
              .collect(Collectors.toList());
   }

   private UserListingsDto buildUserListing(ListingBean listingBean, Language language) {
      ListingDescriptionBean listingDescriptionBean = listingBean.getDescriptions().get(language);
      Optional<ListingImageBean> listingImageBeanOptional = listingImageService.findDefaultImage(listingBean.getId());
      Long imageId = listingImageBeanOptional.isPresent() ? listingImageBeanOptional.get()
              .getId() : null;
      BigDecimal rating = listingReviewService.getRatingByListingId (listingBean.getId());

      Long listingId = listingBean.getId();

      return UserListingsDto.builder()
              .id(listingId)
              .badges(buildListingBadgeDto(listingBadgeService, listingRatingService, listingBean))
              .title(listingDescriptionBean.getName())
              .image(buildImage(listingId, imageId))
              .rating(rating)
              .creationDate(listingBean.getCreationDate())
              .build();
   }

   private String getCountryName(CountryBean countryBean, Language language){
      String name = "";
      if(language == Language.EN){
         name = countryBean.getNameEn();
      }else {
         name = countryBean.getNameFr();
      }
      return name;
   }

   private String getStateName(CountryStateBean countryStateBean, Language language){
      String name = countryStateBean.getDescriptions().get(language).getName();
      return name == null ? "" : name;
   }

   private String getCityName(CityBean cityBean, Language language){
      String name = cityBean.getDescriptions().get(language).getName();
      return name == null ? "" : name;
   }
}
