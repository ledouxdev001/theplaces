package com.hogo.places.srvc.controller.claim;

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
@Sql({"/controller/db/claim/claim-get-create.sql",
        "/controller/db/claim/claim-get-insert.sql"})
class GetListingClaimControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   void testSearch() throws Exception {
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/claims")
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
      resultActions.andExpect(jsonPath("$.claims[0].id").value(2));
      resultActions.andExpect(jsonPath("$.claims[0].status").value("reviewed"));
      resultActions.andExpect(jsonPath("$.claims[0].message").value("claim 2"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo").exists());
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.id").value("1"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.name").value("claim one"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.ownerId").value("1"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo").exists());
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.id").value("2"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.firstName").value("luigi"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.lastName").value("kart"));
   }


   @Test
   void testSearchFrench() throws Exception {
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/claims")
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
      resultActions.andExpect(jsonPath("$.claims[0].id").value(2));
      resultActions.andExpect(jsonPath("$.claims[0].status").value("reviewed"));
      resultActions.andExpect(jsonPath("$.claims[0].message").value("claim 2"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo").exists());
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.id").value("1"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.name").value("premiere reclamation"));
      resultActions.andExpect(jsonPath("$.claims[0].listingOwnershipTo.ownerId").value("1"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo").exists());
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.id").value("2"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.firstName").value("luigi"));
      resultActions.andExpect(jsonPath("$.claims[0].ownerTo.lastName").value("kart"));
   }
}