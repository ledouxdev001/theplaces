package com.hogo.places.srvc.controller.create.reviews;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.controller.reviews.ReviewRequest;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import javax.servlet.http.Cookie;
import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/listing/reviews/reviews-create.sql", "/controller/db/listing/reviews/reviews-insert.sql"})
public class ReviewControllerApiTest extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "4";
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingReviewRepository listingReviewRepository;

   @Test
   public void createReview_givenValueExpectCreated() throws Exception {
      ReviewRequest reviewRequest = new ReviewRequest();
      reviewRequest.setMessage("Le meilleur restaurant de tous les temps");
      reviewRequest.setRating(4);
      reviewRequest.setCreatedAt(LocalDateTime.now());

      MockHttpServletRequestBuilder requestBuilder = buildMock(reviewRequest);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      resultActions.andExpect(jsonPath("$.id").isNumber());

      List<ListingReviewBean> listingReviewBeans = listingReviewRepository.findAll();
      assertThat(listingReviewBeans).isNotEmpty();
      ListingReviewBean listingReviewBean = listingReviewBeans.get(0);
      assertThat(reviewRequest.getMessage()).isEqualTo(listingReviewBean.getMessage());
      assertThat(reviewRequest.getRating()).isEqualTo(listingReviewBean.getRating());
      assertThat(Long.parseLong(USER_ID)).isEqualTo(listingReviewBean.getAuthorId());
   }

   @Test
   public void deleteReviews_shouldSuccess() throws  Exception {
      Long reviewId = 3L;
      Cookie cookie = new Cookie("placeSession", USER_ID);
      ResultActions resultActions = mockMvc.perform(
                      MockMvcRequestBuilders.delete("/v1/listings/2/reviews?id="+reviewId)
                              .contentType(MediaType.APPLICATION_JSON_VALUE)
                              .cookie(cookie)
                              .accept(MediaType.APPLICATION_JSON_VALUE))
              .andDo(print());

      resultActions.andExpect(status().isNoContent());
      ListingReviewBean listingReviewBean = listingReviewRepository.findById(reviewId).get();
      assertThat(listingReviewBean.isDeleted()).isTrue();
   }

   private MockMultipartHttpServletRequestBuilder buildMock(ReviewRequest reviewRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/listings/2/reviews");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(reviewRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
           addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

}