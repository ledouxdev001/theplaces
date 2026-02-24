package com.hogo.places.srvc.controller.edit.location;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import javax.transaction.Transactional;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/edit/location/listing-edit-location-create.sql",
        "/controller/db/edit/location/listing-edit-location-insert.sql"})
public class EditListingLocationControllerIT extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "1";
   private static final Long LISTING_ID = 1L;
   private static final Long LOCATION_ID = 1L;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingLocationRepository listingLocationRepository;


   @Test
   public void create_givenWrongValueExpectBadRequest() throws Exception {
      //Arrange

      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setCity(1L);
      editListingLocationRequest.setCountry("cameroon");
      editListingLocationRequest.setState(1L);
      //wrong value
      editListingLocationRequest.setEmailAddress("elsewh::ere@myplace.com");
      editListingLocationRequest.setFullAddress("Rue de laplace 5650 vermont");
      //wrong value
      editListingLocationRequest.setPhoneNumber("883777;7773");
      editListingLocationRequest.setWebsite("http://www.mywebsite.com");
      editListingLocationRequest.setHidden(true);

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMockPost(editListingLocationRequest, LISTING_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }


   @Test
   public void create_givenRightValueExpectCreated() throws Exception {
      //Arrange

      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setCity(1L);
      editListingLocationRequest.setCountry("cameroon");
      editListingLocationRequest.setState(1L);
      editListingLocationRequest.setEmailAddress("elsewhere@myplace.com");
      editListingLocationRequest.setFullAddress("Rue de laplace 5650 vermont");
      editListingLocationRequest.setPhoneNumber("8837777773");
      editListingLocationRequest.setWebsite("https://www.mywebsite.com");
      editListingLocationRequest.setHidden(true);

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMockPost(editListingLocationRequest, LISTING_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());

      //Assert
      List<ListingLocationBean> listingLocationBeans = listingLocationRepository.findAll();
      assertThat(listingLocationBeans).isNotEmpty();
      assertThat(listingLocationBeans).hasSize(1);
      assertThat(listingLocationBeans.get(0).getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingLocationBeans.get(0).getEmailAddress()).isEqualTo("elsewhere@myplace.com");
      assertThat(listingLocationBeans.get(0).getFullAddress()).isEqualTo("Rue de laplace 5650 vermont");
      assertThat(listingLocationBeans.get(0).getCountryId()).isEqualTo("cameroon");
   }


   @Test
   public void update_givenWrongValueExpectBadRequest() throws Exception {
      //Arrange

      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setCity(1L);
      editListingLocationRequest.setCountry("cameroon");
      editListingLocationRequest.setState(1L);
      //wrong value
      editListingLocationRequest.setEmailAddress("elsewh::ere@myplace.com");
      editListingLocationRequest.setFullAddress("Rue de laplace 5650 vermont");
      //wrong value
      editListingLocationRequest.setPhoneNumber("883777;7773");
      editListingLocationRequest.setWebsite("http://www.mywebsite.com");
      editListingLocationRequest.setHidden(true);

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMockPut(editListingLocationRequest, LISTING_ID, LOCATION_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }


   @Test
   public void update_givenRightValueExpectAccepted() throws Exception {
      //Arrange

      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setCity(2L);
      editListingLocationRequest.setCountry("germany");
      editListingLocationRequest.setState(2L);
      editListingLocationRequest.setEmailAddress("elsewhere@myplace.com");
      editListingLocationRequest.setFullAddress("Rue de laplace 5650 vermont");
      editListingLocationRequest.setPhoneNumber("8837777773");
      editListingLocationRequest.setWebsite("https://www.mywebsite.com");
      editListingLocationRequest.setHidden(true);

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMockPut(editListingLocationRequest, LISTING_ID, LOCATION_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isAccepted());

      //Assert
      List<ListingLocationBean> listingLocationBeans = listingLocationRepository.findAll();
      assertThat(listingLocationBeans).isNotEmpty();
      assertThat(listingLocationBeans).hasSize(1);
      assertThat(listingLocationBeans.get(0).getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingLocationBeans.get(0).getEmailAddress()).isEqualTo("elsewhere@myplace.com");
      assertThat(listingLocationBeans.get(0).getFullAddress()).isEqualTo("Rue de laplace 5650 vermont");
      assertThat(listingLocationBeans.get(0).getCountryId()).isEqualTo("germany");
   }


   private MockHttpServletRequestBuilder buildMockPut(EditListingLocationRequest editListingLocationRequest,
                                                   Long listingId, Long locationId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/"+ listingId+"/locations/"+locationId+"/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingLocationRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

   private MockHttpServletRequestBuilder buildMockPost(EditListingLocationRequest editListingLocationRequest,
                                                   Long listingId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/listings/"+ listingId+"/locations/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingLocationRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }
}
