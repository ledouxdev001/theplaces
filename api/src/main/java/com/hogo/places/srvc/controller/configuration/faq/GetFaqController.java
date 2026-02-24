package com.hogo.places.srvc.controller.configuration.faq;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.faq.FaqBean;
import com.hogo.places.srvc.core.configuration.faq.FaqDescriptionBean;
import com.hogo.places.srvc.core.configuration.faq.FaqService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/faqs", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetFaqController extends AbstractController {
   private final FaqService faqService;

   public GetFaqController(FaqService faqService) {
      this.faqService = faqService;
   }

   @GetMapping(path = "")
   public GetFaqDtos get(Locale locale){
      Language language = getLanguage(locale);
      List<FaqDto> faqDtos = faqService.findAll().stream()
              .sorted(Comparator.comparingInt(FaqBean::getDisplayOrder))
              .map(faqBean -> {
                 FaqDescriptionBean faqDescriptionBean = faqBean.getDescriptions().get(language);
                return FaqDto.builder()
                         .id(faqBean.getId())
                         .displayOrder(faqBean.getDisplayOrder())
                         .question(faqDescriptionBean.getQuestion())
                         .answer(faqDescriptionBean.getAnswer())
                         .build();
              }).collect(Collectors.toList());

      return GetFaqDtos.builder()
              .faqs(faqDtos)
              .build();
   }
}
