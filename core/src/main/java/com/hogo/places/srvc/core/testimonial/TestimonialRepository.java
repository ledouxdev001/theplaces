package com.hogo.places.srvc.core.testimonial;

import java.util.List;

public interface TestimonialRepository {
   TestimonialBean save(TestimonialBean testimonialBean);
   void deleteAll();
   List<TestimonialBean> findAll();
}
