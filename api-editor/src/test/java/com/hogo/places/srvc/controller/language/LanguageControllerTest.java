package com.hogo.places.srvc.controller.language;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.Language.LanguageBean;
import com.hogo.places.srvc.core.configuration.Language.LanguageRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql("/controller/db/language/language-create.sql")
class LanguageControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private LanguageRepository languageRepository;
   @Autowired
   private ObjectMapper objectMapper;

   @Test
   void testSave() throws Exception{
      LanguageRequest languageRequest = new LanguageRequest();
      languageRequest.setCode(Language.FR);
      languageRequest.setName("Francais");
      languageRequest.setEnabled(true);
      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(languageRequest));

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      List<LanguageBean> languageBeans = languageRepository.findAll();
      assertThat(languageBeans.size()).isEqualTo(1);
      assertThat(languageBeans.get(0).getCode()).isEqualTo(Language.FR);
   }

   private MockHttpServletRequestBuilder buildMock(List<LanguageRequest> languageRequests) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/v1/languages")
              .accept(MediaType.APPLICATION_JSON_VALUE)
              .contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(languageRequests));

      return requestBuilder;
   }
}