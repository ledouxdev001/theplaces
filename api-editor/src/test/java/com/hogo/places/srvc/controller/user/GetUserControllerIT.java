package com.hogo.places.srvc.controller.user;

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
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/user/user-get-create.sql", "/controller/db/user/user-get-insert.sql"})
@Transactional
public class GetUserControllerIT extends AbstractRestControllerIntegrationTest {
   @Autowired
   private MockMvc mockMvc;

   @Test
   public void getUser_WithNoGivenValue_ExpectOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMockWithNoGivenValue(Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.users").isArray());
      resultActions.andExpect(jsonPath("$.users[0].firstName")
              .value("Goam"));
      resultActions.andExpect(jsonPath("$.users[0].lastName")
              .value("Gilles"));
   }

   private MockHttpServletRequestBuilder buildMockWithNoGivenValue(Language language) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/users");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE)
              .param("name", "");
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }

   public void getUser_WithGivenValue_ExpectOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMockWithGivenValue(Language.FR);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.users[*]").isArray());
      resultActions.andExpect(jsonPath("$.users[*].firstName")
              .value("Godo"));
      resultActions.andExpect(jsonPath("$.users[*].lastName")
              .value("Martin Camisa"));
   }

   private MockHttpServletRequestBuilder buildMockWithGivenValue(Language language) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/users");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE)
              .param("name", "godomartincamisa");
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
