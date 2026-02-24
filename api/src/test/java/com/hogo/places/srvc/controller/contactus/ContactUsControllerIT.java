package com.hogo.places.srvc.controller.contactus;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.contactus.ContactUsRequest;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.contactus.ContactUsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/contactus/contact-us-create.sql", "/controller/db/contactus/contact-us-insert.sql"})
public class ContactUsControllerIT extends AbstractRestControllerIntegrationTest {
   public static final Language LANGUAGE_VALUE = Language.EN;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private ContactUsRepository contactUsRepository;


   @Test
   public void create_givenNoValueExpectBadRequest() throws Exception {
      ContactUsRequest contactUsRequest = new ContactUsRequest();
      MockHttpServletRequestBuilder requestBuilder = buildMock(contactUsRequest, LANGUAGE_VALUE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void create_givenValueExpectCreated() throws Exception {
      //Arrange
      ContactUsRequest contactUsRequest = new ContactUsRequest();
      contactUsRequest.setName("James Bond");
      contactUsRequest.setEmailAddress("james.bond@mi5.en");
      contactUsRequest.setMessage("Je m'appelle James..., James Bond.");

      MockHttpServletRequestBuilder requestBuilder = buildMock(contactUsRequest, LANGUAGE_VALUE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      resultActions.andExpect(jsonPath("$.id").isNumber());

      List<ContactUsBean> contactUsBeans = contactUsRepository.findAll();
      assertThat(contactUsBeans).isNotEmpty();
      assertThat(contactUsBeans.get(1).getMessage()).isEqualToIgnoringCase("Je m'appelle James..., James Bond.");
      assertThat(contactUsBeans.get(1).getEmailAddress()).isEqualToIgnoringCase("james.bond@mi5.en");
   }


   private MockMultipartHttpServletRequestBuilder buildMock(ContactUsRequest contactUsRequest, Language language)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/contactus/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(contactUsRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);

      return requestBuilder;
   }
}
