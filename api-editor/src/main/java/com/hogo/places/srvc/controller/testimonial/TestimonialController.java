package com.hogo.places.srvc.controller.testimonial;

import com.hogo.places.srvc.core.testimonial.AddTestimonialRequest;
import com.hogo.places.srvc.core.testimonial.TestimonialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/testimonials", produces = MediaType.APPLICATION_JSON_VALUE)
public class TestimonialController {
   private final TestimonialService testimonialService;

   public TestimonialController(TestimonialService testimonialService) {
      this.testimonialService = testimonialService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void create(@Validated @RequestBody List<TestimonialRequest> testimonialRequests){
      List<AddTestimonialRequest> addTestimonialRequests = testimonialRequests
              .stream()
              .map(testimonialRequest -> {
                 AddTestimonialRequest addTestimonialRequest = new AddTestimonialRequest();
                 addTestimonialRequest.setId(testimonialRequest.getId());
                 addTestimonialRequest.setAuthor(testimonialRequest.getAuthor());
                 addTestimonialRequest.setImage(testimonialRequest.getImage());
                 addTestimonialRequest.setLocation(testimonialRequest.getLocation());
                 addTestimonialRequest.setComment(testimonialRequest.getComment());
                 return addTestimonialRequest;
              })
              .collect(Collectors.toList());

      testimonialService.save(addTestimonialRequests);
   }
}
