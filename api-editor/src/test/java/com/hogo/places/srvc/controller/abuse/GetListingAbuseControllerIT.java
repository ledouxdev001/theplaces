package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.Locale;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/abuse/abuse-get-create.sql",
        "/controller/db/abuse/abuse-get-insert.sql"})
class GetListingAbuseControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;
   private static final Long ABUSE_ID = 2L;

   @Test
   void testSearch() throws Exception {
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/abuses")
              .param("countryId", "cameroon")
              .param("cityId", "5")
              .param("status", "REVIEWED");

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.totalItems").value(1));
      resultActions.andExpect(jsonPath("$.totalPages").value(1));
      resultActions.andExpect(jsonPath("$.abuses[0].id").value(2));
      resultActions.andExpect(jsonPath("$.abuses[0].status").value("reviewed"));
      resultActions.andExpect(jsonPath("$.abuses[0].message").value("abuse 2"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo").exists());
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.id").value("1"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.name").value("listing one"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.ownerId").value("1"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo").exists());
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.id").value("2"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.firstName").value("luigi"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.lastName").value("kart"));
   }


   @Test
   void testSearchFrench() throws Exception {
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/abuses")
              .param("countryId", "cameroon")
              .param("cityId", "5")
              .param("status", "REVIEWED");
      addLanguageHeader(requestBuilder, Locale.FRENCH);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.totalItems").value(1));
      resultActions.andExpect(jsonPath("$.totalPages").value(1));
      resultActions.andExpect(jsonPath("$.abuses[0].id").value(2));
      resultActions.andExpect(jsonPath("$.abuses[0].status").value("reviewed"));
      resultActions.andExpect(jsonPath("$.abuses[0].message").value("abuse 2"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo").exists());
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.id").value("1"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.name").value("premier affichage"));
      resultActions.andExpect(jsonPath("$.abuses[0].listingOwnershipTo.ownerId").value("1"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo").exists());
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.id").value("2"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.firstName").value("luigi"));
      resultActions.andExpect(jsonPath("$.abuses[0].ownerTo.lastName").value("kart"));
   }

   @Test
   void shouldReturnSuccessWhenGetAbuseDetails()throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/abuses/"+ABUSE_ID);
      addLanguageHeader(requestBuilder, Locale.FRENCH);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.id").value(2));
      resultActions.andExpect(jsonPath("$.status").value("reviewed"));
      resultActions.andExpect(jsonPath("$.message").value("abuse 2"));
      resultActions.andExpect(jsonPath("$.listingOwnershipTo").exists());
      resultActions.andExpect(jsonPath("$.listingOwnershipTo.id").value("1"));
      resultActions.andExpect(jsonPath("$.listingOwnershipTo.name").value("premier affichage"));
      resultActions.andExpect(jsonPath("$.listingOwnershipTo.ownerId").value("1"));
      resultActions.andExpect(jsonPath("$.ownerTo").exists());
      resultActions.andExpect(jsonPath("$.ownerTo.id").value("2"));
      resultActions.andExpect(jsonPath("$.ownerTo.firstName").value("luigi"));
      resultActions.andExpect(jsonPath("$.ownerTo.lastName").value("kart"));
   }

   @Test
   void shouldReturnBadRequestWhenGetAbuseDetails() throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/abuses/null");
      addLanguageHeader(requestBuilder, Locale.FRENCH);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isBadRequest());
   }
}