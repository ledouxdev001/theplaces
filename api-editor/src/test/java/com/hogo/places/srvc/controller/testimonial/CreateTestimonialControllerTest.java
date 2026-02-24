package com.hogo.places.srvc.controller.testimonial;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.testimonial.AddTestimonialRequest;
import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/testimonial/testimonials-create.sql"})
class CreateTestimonialControllerTest implements WithAssertions {

   @MockBean
   private TestimonialService testimonialService;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;

   @Test
   void create() throws Exception{
      //arrange
      TestimonialRequest testimonialRequest = new TestimonialRequest();
      testimonialRequest.setId(1L);
      testimonialRequest.setAuthor("hogo");
      testimonialRequest.setLocation("Toronto, Canada");
      testimonialRequest.setImage("image");
      testimonialRequest.setComment("comment");
      doNothing().when(testimonialService).save(anyList());
      MockHttpServletRequestBuilder requestBuilder = buildPost(List.of(testimonialRequest));

      //act
      ResultActions resultActions =mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isCreated());
      ArgumentCaptor<List<AddTestimonialRequest>> argumentCaptor = ArgumentCaptor.forClass(List.class);
      verify(testimonialService).save(argumentCaptor.capture());
      assertThat(argumentCaptor.getValue()).isNotEmpty();
      assertThat(argumentCaptor.getValue().get(0).getAuthor()).isEqualToIgnoringCase("hogo");
      assertThat(argumentCaptor.getValue().get(0).getLocation()).isEqualToIgnoringCase("Toronto, Canada");
      assertThat(argumentCaptor.getValue().get(0).getComment()).isEqualToIgnoringCase("comment");
   }

   private MockHttpServletRequestBuilder buildPost(List<TestimonialRequest> testimonialRequests) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/testimonials");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsBytes(testimonialRequests))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}