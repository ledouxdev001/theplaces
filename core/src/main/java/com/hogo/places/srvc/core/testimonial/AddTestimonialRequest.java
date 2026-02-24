package com.hogo.places.srvc.core.testimonial;


import lombok.Data;

@Data
public class AddTestimonialRequest {
   private Long id;
   private String author;
   private String image;
   private String location;
   private String comment;
}
