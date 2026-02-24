package com.hogo.places.srvc.controller.create;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.controller.create.location.ListingLocationRequest;
import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationRepository;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryRepository;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourRepository;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import com.hogo.places.srvc.core.listing.pricing.TypeOfPricing;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
import com.hogo.places.srvc.core.listing.social.ListingSocialRepository;
import com.hogo.places.srvc.core.listing.social.ListingSocialType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/listing-create.sql", "/controller/db/listing-create-insert.sql"})
public class CreateListingControllerIT extends AbstractRestControllerIntegrationTest {
   private static final String USER_ID = "1";
   private static final String COUNTRY_ID = "cameroon";
   private static final Long CATEGORY_ID  = 1L;
   private static final Long STATE_ID = 1L;
   private static final Long CITY_ID = 1L;

   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private ListingRepository listingRepository;
   @Autowired
   private ListingSocialRepository listingSocialRepository;
   @Autowired
   private ListingCategoryRepository listingCategoryRepository;
   @Autowired
   private ListingLocationRepository listingLocationRepository;
   @Autowired
   private ListingPricingRepository listingPricingRepository;
   @Autowired
   private ListingOpenHourRepository listingOpenHourRepository;

   @Test
   public void create_givenNoValueExpectBadRequest() throws Exception {
      CreateListingRequest createListingRequest = new CreateListingRequest();
      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingRequest);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
                                             .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void create_givenValueExpectCreated() throws Exception {
      //listing
      CreateListingRequest createListingRequest = new CreateListingRequest();
      createListingRequest.setName("Le titre");
      createListingRequest.setTagLine("The tag line");
      createListingRequest.setPrice(BigDecimal.TEN);
      createListingRequest.setEmailAddress("luigi@hotmail.com");
      createListingRequest.setDescription("description");
      createListingRequest.setCategoryId(CATEGORY_ID);
      createListingRequest.setTags("tag1,tag2,tag3");
      createListingRequest.setReCaptcha("reCaptcha");

      //listing social
      ListingSocialRequest listingSocialRequest = new ListingSocialRequest();
      listingSocialRequest.setMediaId(ListingSocialType.FACEBOOK.getType());
      listingSocialRequest.setUrl("https://www.facebook.com");
      ListingSocialRequest socialRequestTwitter = new ListingSocialRequest();
      socialRequestTwitter.setMediaId(ListingSocialType.TWITTER.getType());
      socialRequestTwitter.setUrl("https://www.twitter.com");
      ListingSocialRequest socialRequestYoutube = new ListingSocialRequest();
      socialRequestYoutube.setMediaId(ListingSocialType.YOUTUBE.getType());
      socialRequestYoutube.setUrl("https://www.youtube.com");

      createListingRequest.setSocials(List.of(listingSocialRequest, socialRequestTwitter, socialRequestYoutube));

      //listing location
      ListingLocationRequest listingLocationRequest = new ListingLocationRequest();
      listingLocationRequest.setCountryId(COUNTRY_ID);
      listingLocationRequest.setStateId(STATE_ID);
      listingLocationRequest.setCityId(CITY_ID);
      listingLocationRequest.setFullAddress("Rue des parages");
      listingLocationRequest.setPhoneNumber("885 939 9903");
      createListingRequest.setLocation(listingLocationRequest);

      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingRequest);

      //Act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
                                              .andDo(print());

      resultActions.andExpect(status().isCreated());

      resultActions.andExpect(jsonPath("$.id").isNumber());
      List<ListingBean> listings = listingRepository.findAll();

      assertThat(listings).isNotEmpty();
      ListingBean listingBean = listings.get(0);
      Map<Language, ListingDescriptionBean> descriptions = listingBean.getDescriptions();
      assertThat(descriptions).isNotNull();
      ListingDescriptionBean descriptionBean = descriptions.get(Language.EN);
      assertThat(descriptionBean).isNotNull();
      assertThat(descriptionBean.getName()).isEqualTo("Le titre");
      assertThat(descriptionBean.getTagLine()).isEqualTo("The tag line");
      assertThat(descriptionBean.getDescription()).isEqualTo("description");

      List<ListingSocialBean> listingSocialBeans = listingSocialRepository.findByListingId(listingBean.getId());
      assertThat(listingSocialBeans).isNotEmpty();
      ListingSocialBean listingSocialBean = listingSocialBeans.get(0);
      assertThat(listingSocialBean.getSocialMediaId()).isEqualTo(ListingSocialType.FACEBOOK.getType());
      assertThat(listingSocialBean.getUrl()).isEqualTo("https://www.facebook.com");
      assertThat(listingSocialBean.getListingId()).isEqualTo(1L);

      List<ListingCategoryBean> listingCategoryBeans = listingCategoryRepository.findAll();
      assertThat(listingCategoryBeans).isNotEmpty();
      assertThat(listingCategoryBeans).hasSize(1);
      ListingCategoryBean listingCategoryBean = listingCategoryBeans.get(0);
      assertThat(listingCategoryBean.isDefaultCategory()).isTrue();
      assertThat(listingCategoryBean.getCategoryId().equals(1L));
      assertThat(listingCategoryBean.getListingId()).isEqualTo(1L);

      //listing locations
      List<ListingLocationBean> listingLocationBeans = listingLocationRepository.findAll();
      assertThat(listingLocationBeans).isNotEmpty();
      assertThat(listingLocationBeans).hasSize(1);
      assertThat(listingLocationBeans.get(0).getCountryId()).isEqualTo("cameroon");
      assertThat(listingLocationBeans.get(0).getFullAddress()).isEqualTo("Rue des parages");

      //listing pricing
      List<ListingPricingBean> listingPricingBeans = listingPricingRepository.findAll();
      assertThat(listingPricingBeans).isNotEmpty();
      assertThat(listingPricingBeans.get(0).getListingId()).isEqualTo(listingBean.getId());
      assertThat(listingPricingBeans.get(0).getCurrencyId()).isEqualToIgnoringCase("952");
      assertThat(listingPricingBeans.get(0).getType()).isEqualByComparingTo(TypeOfPricing.UNIQUE);

      //listing openHours
      List<ListingOpenHourBean> listingOpenHourBeans = listingOpenHourRepository.findAll();
      assertThat(listingOpenHourBeans).isNotEmpty();
      assertThat(listingOpenHourBeans).hasSize(7);
      assertThat(listingOpenHourBeans.get(0).getListingId()).isEqualTo(listingBean.getId());
      assertThat(listingOpenHourBeans.get(0).getClosingHour()).isEqualToIgnoringCase("-");
      assertThat(listingOpenHourBeans.get(0).getOpeningHour()).isEqualToIgnoringCase("-");
      assertThat(listingOpenHourBeans.get(0).isClosed()).isFalse();
   }

   private MockMultipartHttpServletRequestBuilder buildMock(CreateListingRequest createListingRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/listings");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(createListingRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.EN);
      addUserCookie(requestBuilder, USER_ID);

      return requestBuilder;
   }
}
