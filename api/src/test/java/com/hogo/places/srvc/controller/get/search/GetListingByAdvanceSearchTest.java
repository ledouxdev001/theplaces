package com.hogo.places.srvc.controller.get.search;

import com.hogo.places.srvc.controller.get.GetListingController;
import com.hogo.places.srvc.controller.get.listing.search.GetListingsSearchResponse;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourService;
import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetListingByAdvanceSearchTest implements WithAssertions {

   private static final Long LISTING_ID = 1L;
   private static final String EMAIL_ADDRESS = "koko@popom.fr";
   private static final Locale LOCALE_VALUE = Locale.FRENCH;
   private static  final String COUNTRY_ID = "cameroun";
   private static final Long CITY_ID = 1L;
   private static final String LISTING_TITLE1 = "LEDOUX PLACE fr";
   private static final Long CATEGORY_ID = 1L;
   private static final String CATEGORY_CODE = "restaurant";
   private static final BigDecimal MIN_PRICE = BigDecimal.valueOf(2.5);
   private static final BigDecimal MAX_PRICE = BigDecimal.valueOf(30);
   private static final String OP_CL = "open";
   private static final Set<String> FEATURES = Set.of("");
   private static final Set<BigDecimal> RATINGS = Set.of( BigDecimal.valueOf(3));

   private static final List<ListingSocialBean> LISTING_SOCIAL_BEAN = new ArrayList<>();

   private static  final  String ACTION_TIME = "2023-02-24T12:00:33.010";
   private GetListingController getListingController;
   @Mock
   private SessionComponent sessionComponent;
   @Mock
   private ListingService listingService;
   @Mock
   private ListingCategoryService listingCategoryService;
   @Mock
   private CategoryService categoryService;
   @Mock
   private ListingOpenHourService listingOpenHourService;
   @Mock
   private ListingImageService listingImageService;
   @Mock
   private CountryService countryService;
   @Mock
   private ListingReviewService listingReviewService;
   @Captor
   private ArgumentCaptor<String> listingTitleArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> categoryIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> cityIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Language> languageArgumentCaptor;
   @Captor
   private ArgumentCaptor<Pageable> pageableArgumentCaptor;
   @Captor
   private ArgumentCaptor<Set<String>>  featuresArgumentCaptor;
   @Captor
   private ArgumentCaptor<Set<BigDecimal>>  ratingsArgumentCaptor;
   @Captor
   private ArgumentCaptor<BigDecimal> minPriceArgumentCaptor;
   @Captor
   private ArgumentCaptor<BigDecimal> maxPriceArgumentCaptor;
   @Captor
   private ArgumentCaptor<Boolean> opClArgumentCaptor;
   @Captor
   private ArgumentCaptor<String> countryArgumentCaptor;
   @Captor
   private ArgumentCaptor<DayType> dayTypeArgumentCaptor;
   @Captor
   private ArgumentCaptor<String> timeArgumentCaptor;


   @BeforeEach
   public void setUp() {
      getListingController = new GetListingController(listingService, listingCategoryService,
              categoryService, listingOpenHourService, listingImageService, countryService, null,
              sessionComponent ,listingReviewService, null, null, null, null, null);

      ListingDescriptionBean listingDescriptionBean = new ListingDescriptionBean();
      listingDescriptionBean.setName(LISTING_TITLE1);
      listingDescriptionBean.setTagLine("tagline");
      listingDescriptionBean.setLanguage(Language.FR);
      listingDescriptionBean.setListingId(LISTING_ID);

      ListingOpenHourBean listingOpenHourBean = new ListingOpenHourBean();
      listingOpenHourBean.setId(1L);
      listingOpenHourBean.setDays(DayType.FRIDAY);
      listingOpenHourBean.setOpeningHour("08:00");
      listingOpenHourBean.setClosingHour("20:00");
      listingOpenHourBean.setClosed(false);
      listingOpenHourBean.setListingId(LISTING_ID);

      ListingImageBean listingImageBean = new ListingImageBean();
      listingImageBean.setDefaultImage(true);
      listingImageBean.setOriginalName("url1");
      listingImageBean.setListingId(1L);
      listingImageBean.setId(1L);


      ListingLocationBean listingLocationBean = new ListingLocationBean();
      listingLocationBean.setId(1L);
      listingLocationBean.setListingId(LISTING_ID);
      listingLocationBean.setCountryId(COUNTRY_ID);
      listingLocationBean.setStateId(1L);
      listingLocationBean.setCityId(CITY_ID);


      ListingBean listingBean = new ListingBean();
      listingBean.setId(1L);
      listingBean.addDescription(listingDescriptionBean);
      listingBean.setOpenHours(listingOpenHourBean);
      listingBean.setSocialMedias(LISTING_SOCIAL_BEAN);
      listingBean.setEmailAddress(EMAIL_ADDRESS);
      listingBean.setPrice(BigDecimal.valueOf(2.4));
      listingBean.setImages(listingImageBean);
      listingBean.setId(LISTING_ID);
      listingBean.setLocations(Collections.singletonList(listingLocationBean));

      Page<ListingBean> listingBeanPage = new PageImpl<>(Collections.singletonList(listingBean));

      ListingCategoryBean listingCategoryBean = new ListingCategoryBean();
      listingCategoryBean.setListingId(LISTING_ID);
      listingCategoryBean.setCategoryId(CATEGORY_ID);

      CategoryDescriptionBean categoryDescriptionBean = new CategoryDescriptionBean();
      categoryDescriptionBean.setId(1L);
      categoryDescriptionBean.setName("restaurant");
      categoryDescriptionBean.setCategoryId(CATEGORY_ID);
      categoryDescriptionBean.setLanguage(Language.parse(LOCALE_VALUE.getLanguage()));

      CategoryBean categoryBean = new CategoryBean();
      categoryBean.setId(CATEGORY_ID);
      categoryBean.setCode(CATEGORY_CODE);
      categoryBean.setDescriptions(Collections.singletonMap(Language.parse(LOCALE_VALUE.getLanguage()), categoryDescriptionBean));

      CountryBean countryBean = new CountryBean();
      countryBean.setId("canada");
      countryBean.setCode("+1");

      ListingRatingBean listingRatingBean = new ListingRatingBean();
      listingRatingBean.setId(1L);
      listingRatingBean.setRating(BigDecimal.valueOf(5));
      listingRatingBean.setListingId(LISTING_ID);

      when(sessionComponent.getUser()).thenReturn(null);
      when(categoryService.findCategoryByCode(anyString())).thenReturn(categoryBean);
      when(categoryService.findCategory(anyLong())).thenReturn(Optional.of(categoryBean));
      when(listingCategoryService.getListingCategories(anyLong())).thenReturn(Collections.singletonList(listingCategoryBean));
      when(listingService.getAdvanceSearch(any(Language.class), anyString(), any(BigDecimal.class),
              any(BigDecimal.class), anyString(), anyLong(), anyLong(), anySet(),anySet(), anyBoolean(), any(DayType.class),
              anyString(), any(Pageable.class))).thenReturn(listingBeanPage);
      when(listingReviewService.getRatingByListingId(anyLong())).thenReturn(listingRatingBean.getRating());
      when(listingImageService.findDefaultImage(anyLong())).thenReturn(Optional.of(listingImageBean));
   }

   @Test
   public void getListingByAdvanceSearch_shouldSuccess() {
      //act
      GetListingsSearchResponse getListingsSearchResponse = getListingController.getListingsSearch(LOCALE_VALUE, COUNTRY_ID, LISTING_TITLE1, CATEGORY_CODE,
              CITY_ID, ACTION_TIME, 0, null, new String[]{"name","asc"},MIN_PRICE, MAX_PRICE, OP_CL, FEATURES, RATINGS);

      //Assert
      assertThat(getListingsSearchResponse.getListings().iterator().next().getId()).isEqualTo(LISTING_ID);
      verify(listingService).getAdvanceSearch(languageArgumentCaptor.capture(), countryArgumentCaptor.capture(), minPriceArgumentCaptor.capture(),
              maxPriceArgumentCaptor.capture(), listingTitleArgumentCaptor.capture(),
              categoryIdArgumentCaptor.capture(), cityIdArgumentCaptor.capture(), featuresArgumentCaptor.capture(),
              ratingsArgumentCaptor.capture(), opClArgumentCaptor.capture(), dayTypeArgumentCaptor.capture(),
              timeArgumentCaptor.capture(), pageableArgumentCaptor.capture());

      String languageCaptorValue = languageArgumentCaptor.getValue().getCode();
      assertThat(languageCaptorValue).isEqualTo(LOCALE_VALUE.getLanguage());
      String listingTitleCaptorValue = listingTitleArgumentCaptor.getValue();
      assertThat(listingTitleCaptorValue).isEqualToIgnoringCase(LISTING_TITLE1);
      Long categoryIdCaptorValue = categoryIdArgumentCaptor.getValue();
      assertThat(categoryIdCaptorValue).isEqualTo(CATEGORY_ID);
      Long cityIdCaptorValue = cityIdArgumentCaptor.getValue();
      assertThat(cityIdCaptorValue).isEqualTo(CITY_ID);
   }
}