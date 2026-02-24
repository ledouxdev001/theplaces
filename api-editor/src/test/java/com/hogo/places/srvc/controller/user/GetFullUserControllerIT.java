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
@Sql({"/controller/db/user/userfull-get-create.sql", "/controller/db/user/userfull-get-insert.sql"})
@Transactional
public class GetFullUserControllerIT extends AbstractRestControllerIntegrationTest {
   @Autowired
   private MockMvc mockMvc;

   @Test
   public void getFullUser_ExpectOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMockFull(1L, Language.EN);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.emailAddress")
              .value("godo@gmail.com"));
      resultActions.andExpect(jsonPath("$.country")
              .value("Cameroon"));
   }

   private MockHttpServletRequestBuilder buildMockFull(Long value, Language language) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/users/"+value);
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
