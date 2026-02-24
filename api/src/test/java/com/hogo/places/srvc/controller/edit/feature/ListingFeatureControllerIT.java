package com.hogo.places.srvc.controller.edit.feature;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureBean;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/feature/listing-feature-create.sql","/controller/db/feature/listing-feature-insert.sql"})
public class ListingFeatureControllerIT extends AbstractRestControllerIntegrationTest {
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";
   private static final String FEATURE_ADD = "parking_bicycle";
   private static final String FEATURE_EXISTS = "accept_bank";
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingFeatureRepository listingFeatureRepository;

   @Test
   public void testCreateListingFeatureBean() throws Exception {
      //arrange
      EditListingFeatureRequest editListingFeatureRequest = new EditListingFeatureRequest();
      editListingFeatureRequest.setFeatureIds(List.of(FEATURE_ADD));

      MockHttpServletRequestBuilder requestBuilder = buildMock(LISTING_ID, editListingFeatureRequest);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isAccepted());
      List<ListingFeatureBean> features = listingFeatureRepository.findByListingId(LISTING_ID);
      assertThat(features).hasSize(1);
      ListingFeatureBean listingFeatureBean = features.get(0);
      assertThat(listingFeatureBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingFeatureBean.getFeatureId()).isEqualTo(FEATURE_ADD);
   }

   @Test
   public void testCreateExistingListingFeatureBean() throws Exception {
      //arrange
      EditListingFeatureRequest editListingFeatureRequest = new EditListingFeatureRequest();
      editListingFeatureRequest.setFeatureIds(List.of(FEATURE_EXISTS));
      MockHttpServletRequestBuilder requestBuilder = buildMock(LISTING_ID, editListingFeatureRequest);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isAccepted());
      List<ListingFeatureBean> features = listingFeatureRepository.findByListingId(LISTING_ID);
      assertThat(features).hasSize(1);
      ListingFeatureBean listingFeatureBean = features.get(0);
      assertThat(listingFeatureBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingFeatureBean.getFeatureId()).isEqualTo(FEATURE_EXISTS);
   }

   private MockHttpServletRequestBuilder buildMock(Long listingId, EditListingFeatureRequest editListingFeatureRequest)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/" + listingId + "/features/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingFeatureRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);

      addLanguageCookie(requestBuilder, Language.EN);
      addUserCookie(requestBuilder, USER_ID);

      return requestBuilder;
   }
}
