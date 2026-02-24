package com.hogo.places.srvc.controller.newslettercontacts;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.newsletter.AddNewsLetterContactRequest;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping(path = "/v1/users/newsletter", produces = MediaType.APPLICATION_JSON_VALUE)
public class NewsLetterContactController extends AbstractController {
   private NewsLetterContactService newsLetterContactService;
   private SessionComponent sessionComponent;

   public NewsLetterContactController(NewsLetterContactService newsLetterContactService, SessionComponent sessionComponent) {
      this.newsLetterContactService = newsLetterContactService;
      this.sessionComponent = sessionComponent;
   }

   @PostMapping("/")
   @ResponseStatus(HttpStatus.CREATED)
   public NewsLetterContactResponse create(@Validated @RequestBody NewsLetterContactRequest newsLetterContactRequest,
                                           Locale locale){

      Language language = getLanguage(locale);
      NewsLetterContactResponse newsLetterContactResponse = new NewsLetterContactResponse();
      newsLetterContactResponse.setDataRecaptchaExist(false);

      if (!newsLetterContactRequest.getReCaptcha().isEmpty()) {
         AddNewsLetterContactRequest addNewsLetterContactRequest = createAddNewsLetter(newsLetterContactRequest, language);
         NewsLetterContactBean newsLetterContactBean = newsLetterContactService
                 .createNewsLetterContact(addNewsLetterContactRequest);

         newsLetterContactResponse.setId(newsLetterContactBean.getId());
         newsLetterContactResponse.setDataRecaptchaExist(true);
      }

      return newsLetterContactResponse;
   }

   private AddNewsLetterContactRequest createAddNewsLetter(NewsLetterContactRequest newsLetterContactRequest,
                                                           Language language){
      return AddNewsLetterContactRequest.builder()
              .emailAddress(newsLetterContactRequest.getEmailAddress())
              .language(language)
              .httpReferer(sessionComponent.getHttpReferer())
              .build();
   }
}
