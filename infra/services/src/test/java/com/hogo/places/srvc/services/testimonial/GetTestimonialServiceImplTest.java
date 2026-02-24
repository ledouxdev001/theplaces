package com.hogo.places.srvc.services.testimonial;

import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTestimonialServiceImplTest implements WithAssertions {

   @Mock
   private TestimonialRepository testimonialRepository;
   private TestimonialService testimonialService;

   @BeforeEach
   void setUp(){
      testimonialService = new TestimonialServiceImpl(testimonialRepository);
   }

   @Test
   void findAll() {
      //arrange
      TestimonialBean testimonialBean = new TestimonialBean();
      testimonialBean.setId(1L);
      testimonialBean.setAuthor("HOGO");
      testimonialBean.setImage("image");
      testimonialBean.setComment("comment");
      testimonialBean.setDeleted(false);
      
      when(testimonialRepository.findAll()).thenReturn(List.of(testimonialBean));

      //act
      List<TestimonialBean> actualTestimonialBeans = testimonialService.findAll();

      //assert
      assertThat(actualTestimonialBeans).isNotEmpty();
      assertThat(actualTestimonialBeans.size()).isEqualTo(1);
   }
}