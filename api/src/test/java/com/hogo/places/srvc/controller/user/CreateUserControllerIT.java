package com.hogo.places.srvc.controller.user;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/user/user-create.sql", "/controller/db/user/user-insert.sql"})
public class CreateUserControllerIT extends AbstractRestControllerIntegrationTest {

   private static final Language DEFAULT_LANGUAGE = Language.EN;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private UserRepository userRepository;

   @Test
   public void create_givenWrongValueExpectBadRequest() throws Exception {
      AddUserRequest addUserRequest = new AddUserRequest();
      addUserRequest.setEmailAddress("john.ce;na@wwe.com");
      addUserRequest.setFirstName("Ce=na");
      addUserRequest.setLastName("Joh=n");
      addUserRequest.setPassword("johncena");

      MockHttpServletRequestBuilder requestBuilder = buildMock(addUserRequest, DEFAULT_LANGUAGE);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void create_givenRightValueExpectCreated() throws Exception {
      AddUserRequest addUserRequest = new AddUserRequest();
      addUserRequest.setEmailAddress("john.cena@wwe.com");
      addUserRequest.setFirstName("Cena");
      addUserRequest.setLastName("John");
      addUserRequest.setPassword("johncena");

      MockHttpServletRequestBuilder requestBuilder = buildMock(addUserRequest, DEFAULT_LANGUAGE);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());

      resultActions.andExpect(jsonPath("$.success").value(true));
      List<UserBean> userBeans = userRepository.findAll();

      assertThat(userBeans).isNotEmpty();
      assertThat(userBeans.get(1).getEmailAddress()).isEqualToIgnoringCase("john.cena@wwe.com");
      assertThat(userBeans.get(1).getFirstName()).isEqualToIgnoringCase("cena");
      assertThat(userBeans.get(1).getLastName()).isEqualToIgnoringCase("john");
   }

   private MockMultipartHttpServletRequestBuilder buildMock(AddUserRequest addUserRequest, Language language)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart( "/v1/users");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(addUserRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
