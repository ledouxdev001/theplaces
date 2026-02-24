package com.hogo.places.srvc.controller.testimonial;

import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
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

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/testimonial/testimonials-create.sql",
        "/controller/db/testimonial/testimonials-insert.sql"})
class GetTestimonialControllerTest implements WithAssertions {

   @MockBean
   private TestimonialService testimonialService;
   @Autowired
   private MockMvc mockMvc;

   @Test
   void getTestimonials() throws Exception {
      //arrange
      TestimonialBean testimonialBean = new TestimonialBean();
      testimonialBean.setId(1L);
      testimonialBean.setAuthor("author");
      when(testimonialService.findAll()).thenReturn(List.of(testimonialBean));
      MockHttpServletRequestBuilder requestBuilder = get("/v1/testimonials");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.testimonials").isArray());
      resultActions.andExpect(jsonPath("$.testimonials.[0].id").value("1"));
      resultActions.andExpect(jsonPath("$.testimonials.[0].author").value("author"));
   }
}