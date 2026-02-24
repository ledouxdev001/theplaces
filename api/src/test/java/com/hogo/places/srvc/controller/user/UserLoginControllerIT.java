package com.hogo.places.srvc.controller.user;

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
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/user/login/user-login-create.sql", "/controller/db/user/login/user-login-insert.sql"})
public class UserLoginControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;


   @Test
   public void login_givenValueExpectOk() throws Exception {
      LoginRequest loginRequest = new LoginRequest();
      loginRequest.setEmailAddress("email@email.com");
      loginRequest.setPassword("aaa");

      MockHttpServletRequestBuilder requestBuilder = buildMock(loginRequest);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());

      resultActions.andExpect(jsonPath("$.success").isBoolean());
      resultActions.andExpect(jsonPath("$.firstName").isEmpty());
      resultActions.andExpect(jsonPath("$.lastName").isEmpty());
   }

   @Test
   public void login_givenWrongValueExpectBadRequest() throws Exception {
      LoginRequest loginRequest = new LoginRequest();
      loginRequest.setEmailAddress("email@e=mail.com");
      loginRequest.setPassword("aaa");

      MockHttpServletRequestBuilder requestBuilder = buildMock(loginRequest);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }

   private MockMultipartHttpServletRequestBuilder buildMock(LoginRequest loginRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart( "/v1/users/login");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(loginRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}
