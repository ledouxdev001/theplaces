package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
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
@Sql({"/controller/db/abuse/listing-abuse-create.sql",
        "/controller/db/abuse/listing-abuse-insert.sql"})
class ChangeStatusListingAbuseControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingRepository listingRepository;
   @Autowired
   private ListingAbuseRepository listingAbuseRepository;

   private static final Long ABUSE_ID = 1L;

   @Test
   void shouldReturnSuccessWhenChangeStatusToAccepted() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/abuses/"+ABUSE_ID+"/accepted")
              .accept(MediaType.APPLICATION_JSON_VALUE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isAccepted());
      ListingAbuseBean listingAbuseBean = listingAbuseRepository.findById(ABUSE_ID).get();
      assertThat(listingAbuseBean).isNotNull();
      assertThat(listingAbuseBean.getStatus()).isEqualTo(ListingAbuseStatus.ACCEPTED);
      ListingBean listingBean = listingRepository.findById(listingAbuseBean.getListingId()).get();
      assertThat(listingBean).isNotNull();
      assertThat(listingBean.isEnabled()).isFalse();
   }

   @Test
   void shouldReturnBadRequestWhenChangeStatusToAccepted() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/abuses/null")
              .accept(MediaType.APPLICATION_JSON_VALUE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }
}