package com.hogo.places.srvc.controller.testimonial;

import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/testimonial/testimonials-create.sql",
        "/controller/db/testimonial/testimonials-insert.sql"})
@Transactional
class GetTestimonialControllerIT implements WithAssertions {

   @Autowired
   private TestimonialRepository testimonialRepository;
   @Autowired
   private GetTestimonialController getTestimonialController;
   @Autowired
   private MockMvc mockMvc;

   @Test
   void getTestimonials() throws Exception {
      GetTestimonialsResponse getTestimonialsResponse = getTestimonialController.get();
      assertThat(getTestimonialsResponse).isNotNull();
      List<TestimonialDto> testimonialDtos = getTestimonialsResponse.getTestimonials();

      assertThat(testimonialDtos).isNotEmpty();
      assertThat(testimonialDtos).isNotEmpty();
      assertThat(testimonialDtos.size()).isEqualTo(2);
   }
}