package com.hogo.places.srvc.controller.listings.reviews;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/listings/reviews/listing-review-create.sql",
        "/controller/db/listings/reviews/listing-review-insert.sql"})
public class GetListingReviewControllerTest extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   void shouldReturnSuccessWhenGetListingReview() throws Exception{
      //arrange
      Long LISTING_ID = 1L;
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings/"+LISTING_ID+"/reviews");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.reviews[0].id").isNumber());
      resultActions.andExpect(jsonPath("$.reviews[0].message").value("Merci a la prochaine"));
   }

   @Test
   void shouldReturnBaqRequestWhenGetListingReview() throws Exception {
      //arrange
      Long LISTING_ID = null;
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings/" + LISTING_ID + "/reviews");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isBadRequest());
   }
}
