package com.hogo.places.srvc.controller.testimonial;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TestimonialDto {
   private Long id;
   private String author;
   private String location;
   private String image;
   private String comment;
}
