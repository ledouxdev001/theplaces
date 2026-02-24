package com.hogo.places.srvc.controller.faq;

import com.hogo.places.srvc.core.configuration.faq.AddFaqDescriptionRequest;
import com.hogo.places.srvc.core.configuration.faq.AddFaqRequest;
import com.hogo.places.srvc.core.configuration.faq.FaqService;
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
@RequestMapping(path = "/v1/faqs", produces = MediaType.APPLICATION_JSON_VALUE)
public class FaqController {

   private final FaqService faqService;

   public FaqController(FaqService faqService) {
      this.faqService = faqService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void create(@Validated @RequestBody List<FaqRequest> faqRequestList){

     List<AddFaqRequest> addFaqRequestList = faqRequestList.stream()
                          .map(faqRequest -> {
                             AddFaqRequest addFaqRequest = new AddFaqRequest();
                             addFaqRequest.setDisplayOrder(faqRequest.getDisplayOrder());
                             addFaqRequest.setDescriptions(faqRequest.getDescriptions().stream()
                                     .map(faqDescriptionRequest -> AddFaqDescriptionRequest.builder()
                                             .language(faqDescriptionRequest.getLanguage())
                                             .question(faqDescriptionRequest.getQuestion())
                                             .answer(faqDescriptionRequest.getAnswer())
                                             .build())
                                     .collect(Collectors.toList()));
                             return addFaqRequest;
                          }).collect(Collectors.toList());

      faqService.save(addFaqRequestList);
   }
}
