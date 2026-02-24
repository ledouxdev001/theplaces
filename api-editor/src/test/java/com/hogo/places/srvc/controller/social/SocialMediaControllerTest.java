package com.hogo.places.srvc.controller.social;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.configuration.social.SocialMediaBean;
import com.hogo.places.srvc.core.configuration.social.SocialMediaRepository;
import com.hogo.places.srvc.core.configuration.social.SocialMediaType;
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
@Sql({"/controller/db/social/social-media-create.sql"})
class SocialMediaControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private SocialMediaRepository socialMediaRepository;

   @Test
   void testSave() throws Exception {
      //arrange
      SocialMediaRequest socialMediaRequest = new SocialMediaRequest();
      socialMediaRequest.setType(SocialMediaType.INSTAGRAM);
      socialMediaRequest.setIcon("fab fa-instagram");
      socialMediaRequest.setVisible(true);
      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(socialMediaRequest));
      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isCreated());
      List<SocialMediaBean> socialMediaBeans = socialMediaRepository.findAll();
      assertThat(socialMediaBeans).isNotEmpty();
      assertThat(socialMediaBeans.get(0).getType()).isEqualTo(SocialMediaType.INSTAGRAM);
      assertThat(socialMediaBeans.get(0).getIcon()).isEqualTo("fab fa-instagram");
   }

   private MockHttpServletRequestBuilder buildMock(List<SocialMediaRequest> requests) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/socials");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(requests))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}