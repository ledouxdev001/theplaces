package com.hogo.places.srvc.controller.testimonial;

import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/testimonials", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetTestimonialController {
   
   private final TestimonialService testimonialService;

   public GetTestimonialController(TestimonialService testimonialService) {
      this.testimonialService = testimonialService;
   }
   
   @GetMapping(path = "")
   @ResponseStatus(code = HttpStatus.OK)
   public GetTestimonialsResponse get(){
      List<TestimonialDto> testimonialDtos = testimonialService.findAll().stream()
              .map(testimonialBean -> TestimonialDto.builder()
                      .id(testimonialBean.getId())
                      .author(testimonialBean.getAuthor())
                      .location(testimonialBean.getLocation())
                      .image(buildImage(testimonialBean.getImage(), testimonialBean.getId()))
                      .comment(testimonialBean.getComment())
                      .build())
              .collect(Collectors.toList());        
      
      return GetTestimonialsResponse.builder()
              .testimonials(testimonialDtos)
              .build();
   }

   private String buildImage(String image, Long testimonialId){
      if(image == null){
         return "/v1/testimonials/"+testimonialId+"/images/default";
      }
      return image;
   }
}
