package com.hogo.places.srvc.controller.newsletter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.controller.newslettercontacts.NewsLetterContactRequest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactRepository;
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
@Sql({"/controller/db/newsletter/newsletter-create.sql", "/controller/db/newsletter/newsletter-insert.sql"})
public class NewsLetterContactControllerIT extends AbstractRestControllerIntegrationTest {

   private static final Language LOCALE_LANGUAGE = Language.EN;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private NewsLetterContactRepository newsLetterContactRepository;


   @Test
   public void create_givenNonExistentEmailExpectCreated() throws Exception {
      //Arrange
      NewsLetterContactRequest newsLetterContactRequest = new NewsLetterContactRequest();
      newsLetterContactRequest.setEmailAddress("joni.marco@mymail.com");
      MockHttpServletRequestBuilder requestBuilder = buildMock(newsLetterContactRequest, LOCALE_LANGUAGE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      resultActions.andExpect(jsonPath("$.id").isNumber());

      List<NewsLetterContactBean> newsLetterContactBeans = newsLetterContactRepository.findAll();
      assertThat(newsLetterContactBeans).isNotEmpty();
      assertThat(newsLetterContactBeans.get(0).getEmailAddress()).isEqualToIgnoringCase("email@email.com");
      assertThat(newsLetterContactBeans.get(1).getEmailAddress()).isEqualToIgnoringCase("joni.marco@mymail.com");
   }

   @Test
   public void create_givenExistentEmailExpectCreated() throws Exception {
      //Arrange
      NewsLetterContactRequest newsLetterContactRequest = new NewsLetterContactRequest();
      newsLetterContactRequest.setEmailAddress("email@email.com");
      MockHttpServletRequestBuilder requestBuilder = buildMock(newsLetterContactRequest, LOCALE_LANGUAGE);

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      resultActions.andExpect(jsonPath("$.id").isNumber());

      List<NewsLetterContactBean> newsLetterContactBeans = newsLetterContactRepository.findAll();
      assertThat(newsLetterContactBeans).isNotEmpty();
      assertThat(newsLetterContactBeans.get(0).getEmailAddress()).isEqualToIgnoringCase("email@email.com");
   }


   private MockMultipartHttpServletRequestBuilder buildMock(NewsLetterContactRequest newsLetterContactRequest, Language language)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/users/newsletter/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(newsLetterContactRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, language);
      return requestBuilder;
   }
}
