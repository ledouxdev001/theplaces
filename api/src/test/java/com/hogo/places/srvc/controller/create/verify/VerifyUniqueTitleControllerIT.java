package com.hogo.places.srvc.controller.create.verify;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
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
@Sql({"/controller/db/create/verify/verify-title-create.sql", "/controller/db/create/verify/verify-title-insert.sql"})
public class VerifyUniqueTitleControllerIT extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "1", TITLE_DONT_EXIST = "Name", TITLE_EXIST_VALUE = "Les CAVEURS";
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;


   @Test
   public void verify_givenUnExistentNameValueExpectOk() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = buildMockWhenCreateOrUpdate(TITLE_DONT_EXIST);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.alreadyExist").value(false));
   }

   @Test
   public void verify_givenExistentNameValueExpectOk() throws Exception {
      MockHttpServletRequestBuilder requestBuilder = buildMockWhenCreateOrUpdate(TITLE_EXIST_VALUE);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.alreadyExist").value(true));
   }

   private MockHttpServletRequestBuilder buildMockWhenCreateOrUpdate(String title)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/listings/verifyTitle/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .accept(MediaType.APPLICATION_JSON_VALUE)
              .param("title", title);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }
}
