package com.hogo.places.srvc.controller.testimonial;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Data
public class TestimonialRequest {
   @NotNull
   private Long id;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù,'-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphabetic ")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String author;
   @NotEmpty
   @Pattern(regexp = "^[0-9]+(\\.(png|jpe?g))$", flags = Pattern.Flag.CANON_EQ, message = "Only JPEG, PNG or JPG images are allowed")
   private String image;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù,'-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String location;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù:,'.?!-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String comment;
}
