package com.hogo.places.srvc.controller.user.listing;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.favourite.GetListingFavouriteResponse;
import com.hogo.places.srvc.controller.favourite.ListingFavouriteDto;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/users/favourites", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserListingFavouriteController extends AbstractController {
   private ListingFavouriteService listingFavouriteService;
   private ListingService listingService;
   private CategoryService categoryService;
   private ListingCategoryService listingCategoryService;
   private SessionComponent sessionComponent;

   public UserListingFavouriteController(ListingFavouriteService listingFavouriteService, ListingService listingService,
                                         CategoryService categoryService, ListingCategoryService listingCategoryService,
                                         SessionComponent sessionComponent) {
      this.listingFavouriteService = listingFavouriteService;
      this.listingService = listingService;
      this.categoryService = categoryService;
      this.listingCategoryService = listingCategoryService;
      this.sessionComponent = sessionComponent;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetListingFavouriteResponse get(Locale locale) {
      Language language = getLanguage(locale);
      String userId = sessionComponent.getUser();
      GetListingFavouriteResponse favourites = new GetListingFavouriteResponse();
      favourites.setFavourites(List.of());
      if (userId != null) {
         List<ListingFavouriteBean> listingFavouriteBeans = listingFavouriteService.getByUserId(Long.parseLong(userId));
         List<ListingFavouriteDto> favouriteListings = listingFavouriteBeans.stream()
                 .map(favoriteListingBean -> {
                    ListingFavouriteDto listingFavouriteDto = new ListingFavouriteDto();
                    listingFavouriteDto.setListingId(favoriteListingBean.getListingId());
                    ListingBean listingBean = listingService.findListing(favoriteListingBean.getListingId());
                     ListingDescriptionBean listingDescriptionBean = listingBean.getDescriptions().get(language);
                     if (listingDescriptionBean == null){
                         if(language == Language.EN){
                             listingDescriptionBean = listingBean.getDescriptions().get(Language.FR);
                         }
                         if(language == Language.FR){
                             listingDescriptionBean = listingBean.getDescriptions().get(Language.EN);
                         }
                     }
                    listingFavouriteDto.setListingName(listingDescriptionBean.getName());
                    buildListingCategories(listingFavouriteDto, language);
                    return listingFavouriteDto;
                 })
                 .collect(Collectors.toList());
         favourites.setFavourites(favouriteListings);
      }
      return favourites;
   }

   private void buildListingCategories(ListingFavouriteDto listingFavouriteDto, Language language) {

      Long listingId = listingFavouriteDto.getListingId();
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

      listingFavouriteDto.setCategories(categoryDtoList);
   }

}