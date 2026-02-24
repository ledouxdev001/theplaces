package com.hogo.places.srvc.services.testimonial;

import com.hogo.places.srvc.core.testimonial.AddTestimonialRequest;
import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateTestimonialServiceImplTest implements WithAssertions {

   @Mock
   private TestimonialRepository testimonialRepository;
   private TestimonialService testimonialService;
   @Captor
   private ArgumentCaptor<TestimonialBean> testimonialBeanArgumentCaptor;

   @BeforeEach
   void setUp(){
      testimonialService = new TestimonialServiceImpl(testimonialRepository);
   }

   @Test
   void add() {
      //arrange
      AddTestimonialRequest addTestimonialRequest = new AddTestimonialRequest();
      addTestimonialRequest.setAuthor("hogo");
      addTestimonialRequest.setImage("image");
      addTestimonialRequest.setLocation("Toronto, Canada");
      addTestimonialRequest.setComment("comment");

      when(testimonialRepository.save(any(TestimonialBean.class))).thenAnswer(invocationOnMock -> invocationOnMock.getArgument(0));

      //act
      testimonialService.save(List.of(addTestimonialRequest));

      //assert
      verify(testimonialRepository).save(testimonialBeanArgumentCaptor.capture());
      assertThat(testimonialBeanArgumentCaptor.getValue().getAuthor()).isEqualToIgnoringCase("hogo");
      assertThat(testimonialBeanArgumentCaptor.getValue().getComment()).isEqualToIgnoringCase("comment");
      assertThat(testimonialBeanArgumentCaptor.getValue().getLocation()).isEqualToIgnoringCase("Toronto, Canada");
   }
}