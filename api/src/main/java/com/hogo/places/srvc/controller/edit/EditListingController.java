package com.hogo.places.srvc.controller.edit;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.edit.faq.EditListingFaqDescriptionDto;
import com.hogo.places.srvc.controller.edit.faq.EditListingFaqDto;
import com.hogo.places.srvc.controller.edit.pricing.ListingPricingDto;
import com.hogo.places.srvc.controller.get.ListingFeatureDto;
import com.hogo.places.srvc.controller.get.OpenHoursDto;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import com.hogo.places.srvc.core.system.country.CountryService;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/listings/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public class EditListingController extends AbstractController {
   private ListingService listingService;

   private SessionComponent sessionComponent;

   private CountryService countryService;

   private ListingCategoryService listingCategoryService;

   private CategoryService categoryService;
   private ListingPricingService listingPricingService;
   private ListingImageService listingImageService;

   public EditListingController(ListingService listingService, SessionComponent sessionComponent,
                                CountryService countryService, ListingCategoryService listingCategoryService,
                                CategoryService categoryService, ListingPricingService listingPricingService, ListingImageService listingImageService) {
      this.listingService = listingService;
      this.sessionComponent = sessionComponent;
      this.countryService = countryService;
      this.listingCategoryService = listingCategoryService;
      this.categoryService = categoryService;
      this.listingPricingService = listingPricingService;
      this.listingImageService = listingImageService;
   }

   @GetMapping("/")
   @ResponseStatus(HttpStatus.OK)
   public FullListing getListing(@PathVariable(value = "id") Long listingId, Locale locale) {
      String userId = sessionComponent.getUser();
      FullListing fullListing = new FullListing();
      Language language = getLanguage(locale);
      boolean isMyListing = false;

      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      ListingBean listingBean = listingService.findListing(listingId);
      if(listingBean != null && Long.parseLong(userId) == listingBean.getUserId()) {

         fullListing.setId(listingId);

         fullListing.setAllTimeOpened(listingBean.isAllTimeOpened());

         fullListing.setPricing(buildListingPricing(listingId, listingPricingService));

         fullListing.setDescriptions(buildDescriptions(listingBean.getDescriptions()));

         fullListing.setFaqs(buildListingFaqs(listingBean.getFaqs()));

         List<ListingLocationBean> listingLocationBeans = listingBean.getLocations();
         fullListing.setLocations(buildListingLocation(countryService, listingLocationBeans));

         List<LightCategoryDto> categories = buildListingCategories(listingId, language, listingCategoryService,
                 categoryService);
         fullListing.setCategories(categories);

         fullListing.setOpenHours(buildOpenHourDto(listingBean.getOpenHours()));

         List<ListingFeatureDto> features = listingBean.getFeatures()
                 .stream()
                 .map(f -> ListingFeatureDto.builder()
                         .featureId(f.getFeatureId())
                         .build())
                 .collect(Collectors.toList());
         fullListing.setFeatures(features);

         fullListing.setSocials(getSocials(listingBean));

         List<ListingGalleryImage> listingGalleryImages = listingImageService.getGalleryImages(listingId);
         listingGalleryImages.forEach(listingGalleryImage ->
                 listingGalleryImage.setImage(buildImage(listingId, listingGalleryImage.getId())));

         fullListing.setImages(listingGalleryImages);

         isMyListing = true;
      }
      fullListing.setMyListing(isMyListing);


      return fullListing;
   }

   @DeleteMapping("/")
   @ResponseStatus(code = HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(value = "id") Long listingId){
      String userId = sessionComponent.getUser();
      if(userId == null) {
         throw new UnAuthorizedResourceAccess(listingId, null);
      }
      Long ownerId = Long.parseLong(userId);
      listingService.delete(listingId, ownerId);
   }

   private List<EditListingFaqDto> buildListingFaqs(List<ListingFaqBean> listingFaqBeans) {

      return listingFaqBeans.stream()
              .map(listingFaqBean -> {
                 EditListingFaqDto editListingFaqDto = new EditListingFaqDto();
                 editListingFaqDto.setId(listingFaqBean.getId());
                 List<EditListingFaqDescriptionDto> descriptions = listingFaqBean.getDescriptions()
                         .values()
                         .stream()
                         .map(d -> EditListingFaqDescriptionDto.builder()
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

   private List<EditListingDescriptionDto> buildDescriptions(Map<Language, ListingDescriptionBean> descriptions) {

      return descriptions.values()
              .stream()
              .map(d -> EditListingDescriptionDto.builder()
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

   private ListingPricingDto buildListingPricing(Long listingId) {
      ListingPricingBean listingPricingBean = listingPricingService.findByListingId(listingId);
      ListingPricingDto listingPricingDto =  new ListingPricingDto();

      if(listingPricingBean !=null){
         listingPricingDto.setId(listingPricingBean.getId());
         listingPricingDto.setType(listingPricingBean.getType());
         listingPricingDto.setMaxPrice(listingPricingBean.getMaxPrice());
         listingPricingDto.setMinPrice(listingPricingBean.getMinPrice());
      }

      return listingPricingDto;
   }
}