package com.hogo.places.srvc.controller.listings;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/listings/listing-get-create.sql",
        "/controller/db/listings/listing-get-insert.sql"})
class ListingControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   void getListingsSearch() throws Exception {
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings")
              .param("countryId", "canada");

      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.FR);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.totalItems").value(2));
      resultActions.andExpect(jsonPath("$.totalPages").value(1));
      resultActions.andExpect(jsonPath("$.listings[0].id").value(2));
      resultActions.andExpect(jsonPath("$.listings[0].title").value("PLACE fr"));
      resultActions.andExpect(jsonPath("$.listings[0].category").value("Restaurants"));
   }

   @Test
   void getListingDetails() throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings/1");

      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.FR);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.id").value(1));
      resultActions.andExpect(jsonPath("$.descriptions[0].title").value("LEDOUX PLACE fr"));
      resultActions.andExpect(jsonPath("$.categories[0].name").value("Restaurants"));
   }
}