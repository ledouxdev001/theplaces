package com.hogo.places.srvc.controller;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.edit.pricing.ListingPricingDto;
import com.hogo.places.srvc.controller.get.ListingLocationDto;
import com.hogo.places.srvc.controller.get.ListingSocialDto;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.rating.ListingRatingService;
import com.hogo.places.srvc.core.system.country.CountryService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public abstract class AbstractController {

   protected Language getLanguage(Locale locale) {
      return Language.parse(locale.getLanguage());
   }

   protected List<LightCategoryDto> buildListingCategories(Long listingId, Language language,
                                                           ListingCategoryService listingCategoryService,
                                                           CategoryService categoryService) {
      List<ListingCategoryBean> listingCategoryBeans = listingCategoryService.getListingCategories(listingId);
      List<LightCategoryDto> categoryDtoList = new ArrayList<>();
      listingCategoryBeans.forEach(listingCategoryBean -> {
         CategoryBean categoryBean = categoryService.findCategory(listingCategoryBean.getCategoryId()).orElse(null);
         CategoryDescriptionBean categoryDescriptionBean = categoryBean.getDescriptions().get(language);

         LightCategoryDto categoryDto = LightCategoryDto.builder()
                 .id(categoryBean.getId())
                 .code(categoryBean.getCode())
                 .icon(categoryBean.getIcon())
                 .name(categoryDescriptionBean.getName())
                 .defaultCategory(listingCategoryBean.isDefaultCategory())
                 .build();
         categoryDtoList.add(categoryDto);
      });

      return categoryDtoList;
   }

   protected List<ListingLocationDto> buildListingLocation(CountryService countryService,
                                                         List<ListingLocationBean> listingLocationBeans) {

      List<ListingLocationDto> locations = listingLocationBeans.stream()
              .map(listingLocationBean -> {
                 ListingLocationDto listingLocationDto = new ListingLocationDto();
                 listingLocationDto.setId(listingLocationBean.getId());
                 listingLocationDto.setCountry(listingLocationBean.getCountryId());
                 listingLocationDto.setState(listingLocationBean.getStateId());
                 listingLocationDto.setCity(listingLocationBean.getCityId());
                 listingLocationDto.setFullAddress(listingLocationBean.getFullAddress());
                 listingLocationDto.setFullAddress(listingLocationBean.getFullAddress());
                 listingLocationDto.setPhoneNumber(listingLocationBean.getPhoneNumber());
                 listingLocationDto.setEmailAddress(listingLocationBean.getEmailAddress());
                 listingLocationDto.setWebsite(listingLocationBean.getWebsite());
                 listingLocationDto.setHidden(listingLocationBean.isHidden());
                 listingLocationDto.setDefaultLocation(listingLocationBean.isDefaultLocation());
                 return listingLocationDto;
              })
              .collect(Collectors.toList());

      return locations;
   }

   protected List<ListingSocialDto> getSocials(ListingBean listingBean) {
      List<ListingSocialDto> socials = listingBean.getSocialMedias()
              .stream()
              .map(listingSocialBean -> ListingSocialDto.builder()
                      .url(listingSocialBean.getUrl())
                      .configId(listingSocialBean.getSocialMediaId())
                      .id(listingSocialBean.getId())
                      .build())
              .collect(Collectors.toList());

      return socials;
   }

   protected ListingPricingDto buildListingPricing(Long listingId, ListingPricingService listingPricingService) {
      ListingPricingBean listingPricingBean = listingPricingService.findByListingId(listingId);
      ListingPricingDto listingPricingDto =  new ListingPricingDto();
      if(listingPricingBean != null) {
         listingPricingDto.setId(listingPricingBean.getId());
         listingPricingDto.setType(listingPricingBean.getType());
         listingPricingDto.setMaxPrice(listingPricingBean.getMaxPrice());
         listingPricingDto.setMinPrice(listingPricingBean.getMinPrice());
         listingPricingDto.setCurrencyId(listingPricingBean.getCurrencyId());
      }
      return listingPricingDto;
   }

   protected String buildImage(Long listingId, Long imageId) {
      String relativeUrl = "/v1/listings/" + listingId + "/images/";
      if(imageId == null) {
         return relativeUrl + "default";
      } else {
         return relativeUrl + imageId;
      }
   }

   protected String buildProfileImage(Long userId, Long imageId) {
      return "/v1/users/"+userId+"/images/" + imageId;
   }


   protected List<String> buildListingBadgeDto(ListingBadgeService listingBadgeService,
                                               ListingRatingService listingRatingService,
                                               ListingBean listingBean){
      ListingBadgeBean listingBadgeBean = listingBadgeService.get(listingBean.getId());
      ListingRatingBean listingRatingBean = listingRatingService.findByListingId(listingBean.getId());
      BigDecimal rating = listingRatingBean != null ? listingRatingBean.getRating() : new BigDecimal(0.0);

      List<String> badges = new ArrayList<>();

      //badge <new>
      if (buildBadgeNew(listingBean)){
         badges.add("new");
      }
      //badge <featured>
      if (listingBadgeBean != null && listingBadgeBean.isFeatured()) {
         badges.add("featured");
      }
      //badge <popular>
      if(listingBadgeBean != null){
         Long review = listingBadgeBean.getReviewCount();
         Long favourites = listingBadgeBean.getFavourites();

         if(review > 10 || favourites > 20 || rating.intValue() >= 3){
            badges.add("popular");
         }
      }
      return badges;
   }

   private boolean buildBadgeNew(ListingBean listingBean) {
      boolean result = false;
      LocalDate createdDate = listingBean.getCreationDate().toLocalDate();
      LocalDate actualDate = LocalDateTime.now().toLocalDate();
      int numberOfDays = Period.between(createdDate, actualDate).getDays();
      if(numberOfDays <= 30){
         result = true;
      }
      return result;
   }
}
