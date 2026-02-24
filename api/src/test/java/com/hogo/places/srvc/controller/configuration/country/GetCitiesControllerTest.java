package com.hogo.places.srvc.controller.configuration.country;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import javax.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@Transactional
@RestControllerIntegrationTest
@Sql({"/controller/db/country/country-state-city-create.sql","/controller/db/country/country-state-city-insert.sql"})
public class GetCitiesControllerTest extends AbstractRestControllerIntegrationTest {
   @Autowired
   private MockMvc mockMvc;

   @Test
   public void getCities_returnFrench() throws Exception {

      String url="/v1/configurations/country/canada/state/1/cities";
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.FR,url);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.cities[0].id", Matchers.is(1)));
   }

   @Test
   public void getCities_returnEnglish() throws Exception {

      String url="/v1/configurations/country/canada/state/1/cities";
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.EN, url);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.cities[0].id", Matchers.is(1)));
      resultActions.andExpect(jsonPath("$.cities[0].listingCount", Matchers.is(2)));
   }

   @Test
   public void getCitiesOfCountry_returnFrench() throws Exception {

      String url="/v1/configurations/country/canada/cities";
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.FR, url);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.cities[1].id", Matchers.is(2)));
      resultActions.andExpect(jsonPath("$.cities[1].listingCount", Matchers.is(1)));
   }

   private MockHttpServletRequestBuilder buildMock(Language language, String url) {
      MockHttpServletRequestBuilder requestBuilder = get(url);
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}