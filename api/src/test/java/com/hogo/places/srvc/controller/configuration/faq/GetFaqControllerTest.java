package com.hogo.places.srvc.controller.configuration.faq;

import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/faq/faqs-create.sql",
        "/controller/db/faq/faqs-get-insert.sql"})
class GetFaqControllerTest extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Test
   void testGetFaqs() throws Exception{
      //arrange
      MockHttpServletRequestBuilder requestBuilder = get("/v1/faqs");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.EN);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.faqs[0].id").isNumber());
      resultActions.andExpect(jsonPath("$.faqs[0].displayOrder").isNumber());
      resultActions.andExpect(jsonPath("$.faqs[0].question").value("What is your name?"));
      resultActions.andExpect(jsonPath("$.faqs[0].answer").value("HOGOPLACES TEST en?"));
   }
}