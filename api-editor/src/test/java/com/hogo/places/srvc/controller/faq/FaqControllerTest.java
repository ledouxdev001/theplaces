package com.hogo.places.srvc.controller.faq;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.faq.FaqBean;
import com.hogo.places.srvc.core.configuration.faq.FaqRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/faq/faqs-create.sql"})
class FaqControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private FaqRepository faqRepository;

   @Test
   void testCreate() throws Exception {
      FaqRequest faqRequest = new FaqRequest();
      faqRequest.setDisplayOrder(1);
      FaqDescriptionRequest faqDescriptionRequest_en = new FaqDescriptionRequest();
      faqDescriptionRequest_en.setLanguage(Language.EN);
      faqDescriptionRequest_en.setQuestion("Question en");
      faqDescriptionRequest_en.setAnswer("Answer");
      FaqDescriptionRequest faqDescriptionRequest_fr = new FaqDescriptionRequest();
      faqDescriptionRequest_fr.setLanguage(Language.FR);
      faqDescriptionRequest_fr.setQuestion("Question");
      faqDescriptionRequest_fr.setAnswer("Response");
      faqRequest.setDescriptions(List.of(faqDescriptionRequest_en, faqDescriptionRequest_fr));
      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(faqRequest));

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isCreated());
      List<FaqBean> faqBeans = faqRepository.findAll();
      assertThat(faqBeans).isNotEmpty();
      assertThat(faqBeans.get(0).getDescriptions().get(Language.EN).getQuestion())
              .isEqualToIgnoringCase("Question en");
      assertThat(faqBeans.get(0).getDescriptions().get(Language.FR).getQuestion())
              .isEqualToIgnoringCase("Question");
   }

   private MockHttpServletRequestBuilder buildMock(List<FaqRequest> faqRequestList) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/faqs")
              .accept(MediaType.APPLICATION_JSON_VALUE)
              .contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(faqRequestList));

      return requestBuilder;
   }
}