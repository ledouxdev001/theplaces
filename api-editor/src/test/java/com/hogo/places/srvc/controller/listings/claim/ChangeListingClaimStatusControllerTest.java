package com.hogo.places.srvc.controller.listings.claim;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/claim/listing-claim-create.sql", "/controller/db/claim/listing-claim-insert.sql"})
class ChangeListingClaimStatusControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingClaimRepository claimRepository;
   @Test
   void changeStatusToInReview() throws Exception{
      //arrange
      final Long claimId = 1L;
      final String URL = "/v1/claims/"+claimId+"/in_review";
      MockHttpServletRequestBuilder requestBuilder = buildMock(URL);
      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      //assert
      resultActions.andExpect(status().isAccepted());
      ListingClaimBean listingClaimBean = claimRepository.findById(claimId).get();
      assertThat(listingClaimBean.getStatus()).isEqualTo(ListingClaimStatus.IN_REVIEW);
   }

   @Test
   void changeStatusToClosed() throws Exception{
      //arrange
      final Long claimId = 2L;
      final String URL = "/v1/claims/"+claimId+"/closed";
      MockHttpServletRequestBuilder requestBuilder = buildMock(URL);
      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      //assert
      resultActions.andExpect(status().isAccepted());
      ListingClaimBean listingClaimBean = claimRepository.findById(claimId).get();
      assertThat(listingClaimBean.getStatus()).isEqualTo(ListingClaimStatus.CLOSED);
   }

   @Test
   void changeStatusToReviewed() throws Exception{
      //arrange
      final Long claimId = 3L;
      final String URL = "/v1/claims/"+claimId+"/reviewed";
      MockHttpServletRequestBuilder requestBuilder = buildMock(URL);
      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      //assert
      resultActions.andExpect(status().isAccepted());
      ListingClaimBean listingClaimBean = claimRepository.findById(claimId).get();
      assertThat(listingClaimBean.getStatus()).isEqualTo(ListingClaimStatus.REVIEWED);
   }

   private MockHttpServletRequestBuilder buildMock(String URL) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put(URL)
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}