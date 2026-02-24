package com.hogo.places.srvc.controller.newsletter;

import com.hogo.places.srvc.controller.newsletter.get.NewsLetterDto;
import com.hogo.places.srvc.controller.newsletter.get.GetNewsLetterResponse;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;

@RestController
@Validated
@RequestMapping(path = "/v1/newsletters", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetInfoLetterController {
   private NewsLetterContactService newsLetterContactService;

   public GetInfoLetterController(NewsLetterContactService newsLetterContactService) {
      this.newsLetterContactService = newsLetterContactService;
   }

   @GetMapping(path = "")
   @ResponseStatus(HttpStatus.OK)
   public GetNewsLetterResponse search(@RequestParam(name = "confirmed", required = false) String confirmed,
                                       @RequestParam(defaultValue = "0", name = "page") Integer page) {

      Pageable pageable = PageRequest.of(page, SIZE);

      final Boolean _confirmed = (confirmed == null || confirmed.isEmpty()) ? null : getBooleanValue(confirmed);

      Page<NewsLetterContactBean> newsLetterContactBeanPage = newsLetterContactService.search(_confirmed, pageable);

      List<NewsLetterDto> newsLetters = newsLetterContactBeanPage.stream()
              .map(infoletter -> buildNewsLetter(infoletter))
              .sorted(Comparator.nullsLast(Comparator.comparing(NewsLetterDto::getCreationDate)))
              .collect(Collectors.toList());

      GetNewsLetterResponse response = new GetNewsLetterResponse();
      response.setTotalPages(newsLetterContactBeanPage.getTotalPages());
      response.setTotalItems(newsLetterContactBeanPage.getTotalElements());
      response.setNewsletters(newsLetters);
      response.setCurrentPage(newsLetterContactBeanPage.getNumber());

      return response;
   }

   @GetMapping(path = "/{newsletterId}")
   @ResponseStatus(HttpStatus.OK)
   public NewsLetterDto getInfoLetter(@PathVariable("newsletterId") Long newsletterId) {
      NewsLetterDto infoLetter = null;

      NewsLetterContactBean newsLetterContactBean = newsLetterContactService.getInfoLetter(newsletterId);
      if(newsLetterContactBean != null){
         infoLetter = buildNewsLetter(newsLetterContactBean);
      }

      return infoLetter;
   }

   private boolean getBooleanValue(String value) {
      boolean result;
      if(value.equalsIgnoreCase("yes")){
         result = true;
      }else {
         result = false;
      }
      return result;
   }

   private NewsLetterDto buildNewsLetter(NewsLetterContactBean newsLetterContactBean) {
      return NewsLetterDto.builder()
              .id(newsLetterContactBean.getId())
              .emailAddress(newsLetterContactBean.getEmailAddress())
              .language(newsLetterContactBean.getLanguage())
              .creationDate(newsLetterContactBean.getCreationDate())
              .confirmedDate(newsLetterContactBean.getConfirmedDate())
              .confirmed(newsLetterContactBean.isConfirmed())
              .extra(newsLetterContactBean.getExtra())
              .httpReferer(newsLetterContactBean.getHttpReferer())
              .build();
   }
}
