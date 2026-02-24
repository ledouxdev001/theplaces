package com.hogo.places.srvc.controller.banner;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.configuration.banner.BannerBean;
import com.hogo.places.srvc.core.configuration.banner.BannerRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerSection;
import com.hogo.places.srvc.core.configuration.banner.BannerType;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql("/controller/db/banner/banner-create.sql")
class BannerControllerTest implements WithAssertions {
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private BannerRepository bannerRepository;

   @Test
   public void testSave() throws Exception {
      BannerImageRequest bannerImageRequest = new BannerImageRequest();
      bannerImageRequest.setEnabled(true);
      bannerImageRequest.setClientId("123");
      BannerRequest createBannerRequest = new BannerRequest();
      createBannerRequest.setName("banner1920x890");
      createBannerRequest.setType(BannerType.WEB);
      createBannerRequest.setSection(BannerSection.HOME);
      createBannerRequest.setImages(List.of(bannerImageRequest));
      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(createBannerRequest));

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      List<BannerBean> bannerBeans = bannerRepository.findAll();
      assertThat(bannerBeans).isNotEmpty();
      assertThat(bannerBeans.get(0).getName()).isEqualToIgnoringCase("banner1920x890");
      assertThat(bannerBeans.get(0).getType()).isEqualTo(BannerType.WEB);
      assertThat(bannerBeans.get(0).getSection()).isEqualTo(BannerSection.HOME);
   }

   private MockHttpServletRequestBuilder buildMock(List<BannerRequest> requests)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/banners");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(requests))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}