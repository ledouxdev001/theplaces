package com.hogo.places.srvc.controller.configuration;


import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import org.junit.jupiter.api.Disabled;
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

@Disabled
@Transactional
@RestControllerIntegrationTest
@Sql({"/controller/db/configuration/configuration-get.sql","/controller/db/configuration/configuration-get-insert.sql"})
public class GetConfigurationControllerTest extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   public void getConfigurations_returnFrench() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
                                             .andDo(print());

      resultActions.andExpect(jsonPath("$.countries[0].name").value("Afghanistan"));
      resultActions.andExpect(jsonPath("$.countries[1].id").value("cameroon"));
      resultActions.andExpect(jsonPath("$.countries[1].name").value("Cameroun"));

      resultActions.andExpect(jsonPath("$.categories[0].id").value("1"));
      resultActions.andExpect(jsonPath("$.categories[0].name").value("mario"));
      resultActions.andExpect(jsonPath("$.categories[0].listingCount").value("2"));
      resultActions.andExpect(jsonPath("$.categories[1].name").value("luna"));
      resultActions.andExpect(jsonPath("$.categories[1].label").value("luna"));
      resultActions.andExpect(jsonPath("$.categories[1].listingCount").value("1"));
   }

   @Test
   public void getConfigurations_returnEnglish() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = buildMock(Language.EN);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(jsonPath("$.countries[0].name").value("Afghanistan"));
      resultActions.andExpect(jsonPath("$.countries[1].id").value("cameroon"));
      resultActions.andExpect(jsonPath("$.countries[1].name").value("Cameroon"));

      resultActions.andExpect(jsonPath("$.categories[0].name").value("toad"));
      resultActions.andExpect(jsonPath("$.categories[0].listingCount").value("2"));
      resultActions.andExpect(jsonPath("$.categories[1].id").value("2"));
      resultActions.andExpect(jsonPath("$.categories[1].name").value("luigi"));
      resultActions.andExpect(jsonPath("$.categories[1].label").value("luigi"));
      resultActions.andExpect(jsonPath("$.categories[1].listingCount").value("1"));
   }

   private MockHttpServletRequestBuilder buildMock(Language language) {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/configurations");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
