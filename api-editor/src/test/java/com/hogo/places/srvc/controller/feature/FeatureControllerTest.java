package com.hogo.places.srvc.controller.feature;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.feature.FeatureBean;
import com.hogo.places.srvc.core.feature.FeatureRepository;
import org.assertj.core.api.WithAssertions;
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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql("/controller/db/feature/feature-create.sql")
class FeatureControllerTest implements WithAssertions {

   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private FeatureRepository featureRepository;
   private static final String FEATURE_ID = "accept_bank";
   private static final String FEATURE_NAME_FR = "Accepte les cartes bancaires";
   private static final String FEATURE_ICON = "la la-cc-mastercard";

   @Test
   void testSave() throws Exception{
      FeatureDescriptionRequest featureDescriptionRequest = new FeatureDescriptionRequest();
      featureDescriptionRequest.setName(FEATURE_NAME_FR);
      featureDescriptionRequest.setDescription("descriptions");
      featureDescriptionRequest.setLanguage(Language.FR);
      FeatureRequest createFeatureRequest = new FeatureRequest();
      createFeatureRequest.setId(FEATURE_ID);
      createFeatureRequest.setIcon(FEATURE_ICON);
      createFeatureRequest.setCode("accept_bank");
      createFeatureRequest.setVisible(true);
      createFeatureRequest.setDescriptions(List.of(featureDescriptionRequest));
      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(createFeatureRequest));

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      List<FeatureBean> featureBeans = featureRepository.findAvailable();
      assertThat(featureBeans).isNotNull();
      assertThat(featureBeans.get(0).getId()).isEqualToIgnoringCase(FEATURE_ID);
      assertThat(featureBeans.get(0).getIcon()).isEqualToIgnoringCase(FEATURE_ICON);
      assertThat(featureBeans.get(0).getDescriptions().get(Language.FR).getName()).isEqualTo(FEATURE_NAME_FR);
   }

   private MockMultipartHttpServletRequestBuilder buildMock(List<FeatureRequest> featureRequests)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/features");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(featureRequests))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}