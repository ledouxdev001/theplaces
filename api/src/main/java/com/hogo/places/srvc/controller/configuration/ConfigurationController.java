package com.hogo.places.srvc.controller.configuration;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.configuration.banner.BannerResponse;
import com.hogo.places.srvc.controller.configuration.country.CityDto;
import com.hogo.places.srvc.controller.configuration.country.CountryDto;
import com.hogo.places.srvc.controller.configuration.country.CurrencyDto;
import com.hogo.places.srvc.controller.configuration.country.StateDto;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.Language.LanguageService;
import com.hogo.places.srvc.core.configuration.banner.BannerBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageService;
import com.hogo.places.srvc.core.configuration.banner.BannerService;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageBean;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageService;
import com.hogo.places.srvc.core.configuration.social.SocialMediaBean;
import com.hogo.places.srvc.core.configuration.social.SocialMediaService;
import com.hogo.places.srvc.core.feature.FeatureBean;
import com.hogo.places.srvc.core.feature.FeatureService;
import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityDescriptionBean;
import com.hogo.places.srvc.core.system.country.CityImageBean;
import com.hogo.places.srvc.core.system.country.CityImageService;
import com.hogo.places.srvc.core.system.country.CityService;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.system.country.CountryStateService;
import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.Pattern;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/configurations", produces = MediaType.APPLICATION_JSON_VALUE)
public class ConfigurationController extends AbstractController {

   private CategoryService categoryService;
   private CountryService countryService;
   private ListingService listingService;
   private FeatureService featureService;
   private SocialMediaService socialMediaService;
   private CurrenciesService currenciesService;
   private LanguageService languageService;
   private BannerService bannerService;
   private BannerImageService bannerImageService;
   private CityImageService cityImageService;
   private CountryStateService countryStateService;
   private CityService cityService;
   private CategoryImageService categoryImageService;

   public ConfigurationController(CategoryService categoryService, CountryService countryService,
                                  ListingService listingService, FeatureService featureService,
                                  SocialMediaService socialMediaService, CurrenciesService currenciesService,
                                  LanguageService languageService, BannerService bannerService,
                                  BannerImageService bannerImageService, CityImageService cityImageService,
                                  CountryStateService countryStateService,
                                  CityService cityService, CategoryImageService categoryImageService) {
      this.categoryService = categoryService;
      this.countryService = countryService;
      this.listingService = listingService;
      this.featureService = featureService;
      this.socialMediaService = socialMediaService;
      this.currenciesService = currenciesService;
      this.languageService = languageService;
      this.bannerService = bannerService;
      this.bannerImageService = bannerImageService;
      this.cityImageService = cityImageService;
      this.countryStateService = countryStateService;
      this.cityService = cityService;
      this.categoryImageService = categoryImageService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetConfigurationResponse getConfiguration(Locale locale, @RequestParam(name = "countryId")
                                                   @Pattern(regexp = "^[a-zA-Z0-9-_]*$", flags = Pattern.Flag.CANON_EQ,
                                                           message = "should be alphanumeric")
                                                           String countryId,
                                                    @RequestParam(name = "cityId", required = false) Long cityId) {
      Language language = getLanguage(locale);
      GetConfigurationResponse getConfigurationResponse = new GetConfigurationResponse();

      Map<Long, Long> listingsCount = listingService.getListingCountPerCategory(countryId, cityId);
      List<CategoryDto> categories = categoryService.findAvailable()
              .stream()
              .map(categoryBean -> buildCategory(categoryBean, language, listingsCount))
              .sorted(Comparator.comparing(CategoryDto::getName))
              .collect(Collectors.toList());
      getConfigurationResponse.setCategories(categories);

      List<CountryDto> countries = countryService.getAllAvailable()
              .stream()
              .map(countryBean -> buildCountry(countryBean,language))
              .collect(Collectors.toList());
      getConfigurationResponse.setCountries(countries);

      List<FeatureDto> features = featureService.findAvailable()
              .stream()
              .map(feature -> buildFeatureDto(feature, language))
              .collect(Collectors.toList());
      getConfigurationResponse.setFeatures(features);

      List<SocialMediaDto> socials = socialMediaService.findVisibleIsTrue()
              .stream()
              .map(social -> buildSocialMediaDto(social))
              .collect(Collectors.toList());
      getConfigurationResponse.setSocials(socials);

      getConfigurationResponse.setLanguages(buildLanguages());

      List<CurrencyDto> currencies = currenciesService.findAll()
             .stream()
             .map(currenciesBean -> buildCurrencyDto(currenciesBean))
             .collect(Collectors.toList());

      List<BannerBean> bannerBeans = bannerService.findAll();
      getConfigurationResponse.setBanners(buildBanners(bannerBeans, bannerImageService));

      getConfigurationResponse.setCurrencies(currencies);

      return getConfigurationResponse;
   }

   private CategoryDto buildCategory(CategoryBean categoryBean, Language language, Map<Long, Long> listingsCount) {
      CategoryDescriptionBean categoryDescriptionBean = categoryBean.getDescriptions().get(language);
      Long id = categoryBean.getId();
      Long imageId;
      Long count = listingsCount.get(id);
      CategoryImageBean categoryImageBean = categoryImageService.getCategoryImage(id);
      imageId = categoryImageBean == null ? null : categoryImageBean.getId();
      CategoryDto categoryDto = CategoryDto.builder()
              .id(id)
              .code(categoryBean.getCode())
              .icon(categoryBean.getIcon())
              .image(buildCategoryImage(id, imageId))
              .displayOnHomePage(categoryBean.isDisplayOnHomePage())
              .homePageColor(categoryBean.getHomePageColor())
              .name(categoryDescriptionBean == null ? "" : categoryDescriptionBean.getName())
              .listingCount(count == null ? 0L : count)
              .enabled(categoryBean.isVisible())
              .build();
      return categoryDto;
   }

   private CountryDto buildCountry(CountryBean countryBean, Language language) {
      CountryDto countryDto = new CountryDto();
      countryDto.setId(countryBean.getId());
      countryDto.setDialCode(countryBean.getCode());
      countryDto.setName(language.equals(Language.FR)? countryBean.getNameFr() : countryBean.getNameEn());
      countryDto.setEnabled(countryBean.getEnabled());


      //TODO only load the selected country's states,
      List<StateDto> states = countryStateService.getAvailableStatesOfCountry(countryBean.getId())
              .stream()
              .map(countryStateBean -> buildState(countryStateBean, language))
              .collect(Collectors.toList());

      if(states.isEmpty()){
         countryDto.setHasState(false);
      }
      else{
         countryDto.setHasState(true);
      }
      countryDto.setStates(states);

      return countryDto;
   }

   private CityDto buildCity(CityBean cityBean, Language language, Map<Long, Long> listingsCount) {
      CityDescriptionBean cityDescriptionBean = cityBean.getDescriptions().get(language);
      Long count = 0L;
      if(listingsCount != null) {
         count = listingsCount.get(cityBean.getId());
      }

      CityImageBean cityImageBean = cityImageService.findByCityImage(cityBean.getId()).orElse(null);
      Long imageId = cityImageBean == null ? null : cityImageBean.getId();

      CityDto cityDto = CityDto.builder()
              .id(cityBean.getId())
              .name(cityDescriptionBean.getName())
              .image(buildCityImage(cityBean.getId(), imageId))
              .listingCount(count == null ? 0L : count)
              .enabled(cityBean.isEnabled())
              .build();
      return cityDto;
   }

   private StateDto buildState(CountryStateBean countryStateBean, Language language) {
      CountryStateDescriptionBean countryStateDescriptionBean = countryStateBean.getDescriptions()
                                    .get(language);
      Map<Long, Long> listingsCount = listingService.getListingCountPerCity();
      StateDto stateDto = StateDto.builder()
              .id(countryStateBean.getId())
              .name(countryStateDescriptionBean.getName())
              .enabled(countryStateBean.isEnabled())
              .build();

      List<CityDto> cities = cityService.getAvailableCitiesOfState(countryStateBean.getId())
              .stream()
              .map(cityBean -> buildCity(cityBean, language, listingsCount))
              .sorted(Comparator.nullsLast(Comparator.comparing(CityDto::getName)))
              .collect(Collectors.toList());
      stateDto.setTowns(cities);
      return stateDto;
   }

   private FeatureDto buildFeatureDto(FeatureBean featureBean, Language language) {
      return FeatureDto.builder()
              .icon(featureBean.getIcon())
              .id(featureBean.getId())
              .label(featureBean.getDescriptions().get(language).getName())
              .enabled(featureBean.isVisible())
              .build();
   }

   private SocialMediaDto buildSocialMediaDto(SocialMediaBean socialMediaBean) {
      return SocialMediaDto.builder()
              .icon(socialMediaBean.getIcon())
              .id(socialMediaBean.getId())
              .type(socialMediaBean.getType())
              .enabled(socialMediaBean.isVisible())
              .build();
   }

   private List<SupportedLanguageDto> buildLanguages() {
      return languageService.get().stream()
              .map(languageBean ->
                      SupportedLanguageDto.builder()
                              .name(languageBean.getName())
                              .code(languageBean.getCode().getCode())
                              .build())
              .collect(Collectors.toList());
   }

   private CurrencyDto buildCurrencyDto(CurrenciesBean currenciesBean){
      return CurrencyDto.builder()
              .id(currenciesBean.getId())
              .name(currenciesBean.getName())
              .code(currenciesBean.getCode())
              .symbol(currenciesBean.getSymbol())
              .enabled(currenciesBean.getVisible())
              .build();
   }

   private List<BannerResponse> buildBanners(List<BannerBean> bannerBeans,
                                             BannerImageService bannerImageService){
      return  bannerBeans
              .stream()
              .map(bannerBean -> {
                 BannerImageBean bannerImageBean = bannerImageService.findDefaultImage(bannerBean.getId());
                 String defaultImage = buildBannerImage(bannerBean.getId(), bannerImageBean == null ? null : bannerImageBean.getId());
                 List<String> images = new ArrayList<>();
                 images.add(defaultImage);
                 BannerResponse bannerResponse = new BannerResponse();
                 bannerResponse.setType(bannerBean.getType());
                 bannerResponse.setSection(bannerBean.getSection());
                 bannerBean.getImages().values()
                         .forEach(bannerImage -> {
                            if(!bannerImage.isDefaultImage() && bannerImage.isEnabled() && !bannerImageBean.isDeleted()){
                               images.add(buildBannerImage(bannerBean.getId(), bannerImage.getId()));
                            }
                         });
                 bannerResponse.setImages(images);


                 return bannerResponse;
              })
              .collect(Collectors.toList());
   }

   private String buildBannerImage(Long bannerId, Long imageId){
      if (imageId == null){
         return "/v1/banners/" + bannerId + "/images/default";
      }
      return "/v1/banners/" + bannerId + "/images/" + imageId;
   }

   private String buildCityImage(Long cityId, Long imageId) {
      if (imageId == null){
         return "/v1/cities/" + cityId + "/images/default";
      }
      return "/v1/cities/" + cityId + "/images/" + imageId;
   }

   private String buildCategoryImage(Long categoryId, Long imageId){
      if (imageId == null){
         return "/v1/categories/" + categoryId + "/images/default";
      }
      return "/v1/categories/" + categoryId + "/images/" + imageId;
   }
}
