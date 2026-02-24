package com.hogo.places.srvc.persistence.jpa.testimonial;

import com.hogo.places.srvc.core.testimonial.TestimonialBean;
import com.hogo.places.srvc.core.testimonial.TestimonialRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaTestimonialRepository extends JpaRepository<TestimonialBean, Long>, TestimonialRepository {
}
