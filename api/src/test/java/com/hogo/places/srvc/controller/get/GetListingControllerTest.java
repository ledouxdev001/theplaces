package com.hogo.places.srvc.controller.get;

import com.fasterxml.jackson.core.JsonProcessingException;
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
@Sql({"/controller/db/listing-create.sql", "/controller/db/listing-create-insert.sql"})
public class GetListingControllerTest extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   public void get_listingOpenHours_givenValueExpectedOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMock(1L, Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.openingHoursResponse.allTimeOpened").isBoolean());
      resultActions.andExpect(jsonPath("$.openingHoursResponse.openHours[0].id").isNumber());
      resultActions.andExpect(jsonPath("$.openingHoursResponse.openHours[0].days")
              .value("tuesday"));
      resultActions.andExpect(jsonPath("$.openingHoursResponse.openHours[1].days")
              .value("TUESDAY"));
      resultActions.andExpect(jsonPath("$.openingHoursResponse.openHours[2].closinghour")
              .value("13:00"));
   }

   @Test
   public void getListingContact_ExpectOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMock(1L, Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.contactResponse.emailAddress")
              .value("dariobalotelli@kmail.com"));
      resultActions.andExpect(jsonPath("$.contactResponse.fullAddress")
              .value("Rue des codes sources, 454 azzerres"));
   }

   @Test
   public void getListingCategories_ExpectOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMock(1L, Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.categoriesResponse[0].title")
              .value("Shopping"));
      resultActions.andExpect(jsonPath("$.categoriesResponse[1].name")
              .value("Sante et bien etree"));
   }

   private MockHttpServletRequestBuilder buildMock(Long value, Language language) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings/"+value+"/listingdetails");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
