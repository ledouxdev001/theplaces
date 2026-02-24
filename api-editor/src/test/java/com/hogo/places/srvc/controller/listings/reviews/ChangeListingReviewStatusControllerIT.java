package com.hogo.places.srvc.controller.listings.reviews;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/listings/reviews/listing-review-create.sql",
        "/controller/db/listings/reviews/listing-review-insert.sql"})
public class ChangeListingReviewStatusControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingReviewRepository listingReviewRepository;

   private static final Long REVIEW_ID = 2L;

   @Test
   void shouldReturnSuccessWhenChangeStatusToHidden() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = buildMock(REVIEW_ID);

      ResultActions  resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isAccepted());
      Optional<ListingReviewBean> optional = listingReviewRepository.findById(REVIEW_ID);
      assertThat(optional).isNotEmpty();
      assertThat(optional.get().getStatus()).isEqualTo(ListingReviewStatus.HIDDEN);
   }

   @Test
   void shouldReturnBadRequestWhenChangeStatusToHidden() throws Exception{

      MockHttpServletRequestBuilder requestBuilder = buildMock(null);

      ResultActions  resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }

   private MockHttpServletRequestBuilder buildMock(Long reviewId) {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/1/reviews/"+reviewId+"/hidden")
              .accept(MediaType.APPLICATION_JSON_VALUE);

      return requestBuilder;
   }
}