package com.hogo.places.srvc.core.testimonial;

import java.util.List;

public interface TestimonialService {
   void save(List<AddTestimonialRequest> addTestimonialRequests);
   List<TestimonialBean> findAll();
}
