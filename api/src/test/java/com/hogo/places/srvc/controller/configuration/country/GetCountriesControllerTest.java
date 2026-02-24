package com.hogo.places.srvc.controller.configuration.country;


import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.Constants;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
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
/*
 *     ce test permet de retourner la version francais et anglais des pays
 * */
@Transactional
@RestControllerIntegrationTest
@Sql({"/controller/db/country/country-state-city-create.sql","/controller/db/country/country-state-city-insert.sql"})
public class GetCountriesControllerTest extends AbstractRestControllerIntegrationTest {


   private MockMvc mockMvc;

   @Test
   public void getCountries_returnFrench() throws Exception {

      String url = "/v1/configurations/countries";
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.FR, url);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(jsonPath("$.countries[0].name").value("Afghanistan"));
      resultActions.andExpect(jsonPath("$.countries[1].id").value("cameroon"));
      resultActions.andExpect(jsonPath("$.countries[1].name").value("Cameroun"));
   }

   @Test
   public void getCountries_returnEnglish() throws Exception {
      String url= "/v1/configurations";
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.EN, url);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(jsonPath("$.countries[0].name").value("Afghanistan"));
      resultActions.andExpect(jsonPath("$.countries[1].id").value("cameroon"));
      resultActions.andExpect(jsonPath("$.countries[1].name").value("Cameroon"));
   }

   private MockHttpServletRequestBuilder buildMock(Language language, String url) {
      MockHttpServletRequestBuilder requestBuilder = get(url);
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE)
              .header(Constants.X_LANGUAGE, language.getCode());
      return requestBuilder;
   }
}