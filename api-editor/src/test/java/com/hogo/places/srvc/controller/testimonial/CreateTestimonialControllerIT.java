package com.hogo.places.srvc.controller.testimonial;

import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

@RestControllerIntegrationTest
@Sql({"/controller/db/testimonial/testimonials-create.sql"})
public class CreateTestimonialControllerIT implements WithAssertions {
   @Autowired
   private TestimonialController testimonialController;
   @Autowired
   private TestimonialRepository testimonialRepository;

   @Test
   void create(){
      TestimonialRequest testimonialRequest = new TestimonialRequest();
      testimonialRequest.setId(1L);
      testimonialRequest.setAuthor("hogo");
      testimonialRequest.setLocation("Toronto, Canada");
      testimonialRequest.setImage("image");
      testimonialRequest.setComment("comment");

      testimonialController.create(List.of(testimonialRequest));

      List<TestimonialBean> testimonialBeans = testimonialRepository.findAll();
      assertThat(testimonialBeans).isNotEmpty();
      assertThat(testimonialBeans.get(0).getAuthor()).isEqualToIgnoringCase("hogo");
      assertThat(testimonialBeans.get(0).getLocation()).isEqualToIgnoringCase("Toronto, Canada");
      assertThat(testimonialBeans.get(0).getComment()).isEqualToIgnoringCase("comment");
   }
}
