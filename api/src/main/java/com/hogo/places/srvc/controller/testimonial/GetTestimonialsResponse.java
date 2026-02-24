package com.hogo.places.srvc.controller.testimonial;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetTestimonialsResponse {
   private List<TestimonialDto> testimonials;
}
