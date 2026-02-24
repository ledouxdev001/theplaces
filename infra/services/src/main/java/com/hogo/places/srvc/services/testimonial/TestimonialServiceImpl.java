package com.hogo.places.srvc.services.testimonial;

import com.hogo.places.srvc.core.testimonial.AddTestimonialRequest;
import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TestimonialServiceImpl implements TestimonialService {

   private final TestimonialRepository testimonialRepository;

   public TestimonialServiceImpl(TestimonialRepository testimonialRepository) {
      this.testimonialRepository = testimonialRepository;
   }

   @Transactional
   @Override
   public void save(List<AddTestimonialRequest> addTestimonialRequests) {
      testimonialRepository.deleteAll();
      addTestimonialRequests.forEach(addTestimonialRequest -> {
         TestimonialBean testimonialBean = new TestimonialBean();
         testimonialBean.setId(addTestimonialRequest.getId());
         testimonialBean.setAuthor(addTestimonialRequest.getAuthor());
         testimonialBean.setImage(addTestimonialRequest.getImage());
         testimonialBean.setLocation(addTestimonialRequest.getLocation());
         testimonialBean.setComment(addTestimonialRequest.getComment());

         testimonialRepository.save(testimonialBean);
      });
   }

   @Override
   public List<TestimonialBean> findAll() {
      return testimonialRepository.findAll();
   }
}