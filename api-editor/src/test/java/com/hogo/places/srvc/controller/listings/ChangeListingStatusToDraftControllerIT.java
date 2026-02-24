package com.hogo.places.srvc.controller.listings;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingStatus;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/listings/listing-get-create.sql",
        "/controller/db/listings/listing-status-insert.sql"})
class ChangeListingStatusToDraftControllerIT implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private ListingRepository listingRepository;

   @Test
   void shouldReturnBadRequestWhenChangeStatusToRejected() throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = buildMock(null);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   void shouldReturnSuccessWhenChangeStatusToRejected() throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = buildMock(2L);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isAccepted());
      ListingBean listingBean = listingRepository.findById(2L).get();
      assertThat(listingBean.getStatus()).isEqualTo(ListingStatus.DRAFT);
   }

   private MockHttpServletRequestBuilder buildMock(Long listingId) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/"+listingId+"/rejected")
              .accept(MediaType.APPLICATION_JSON_VALUE);

      return requestBuilder;
   }
}