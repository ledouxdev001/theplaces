package com.hogo.places.srvc.contactus;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.contactus.AddContactUsRequest;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.contactus.ContactUsService;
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
@RequestMapping(path = "/v1/contactus", produces = MediaType.APPLICATION_JSON_VALUE)
public class ContactUsController extends AbstractController {
   private ContactUsService contactUsService;

   public ContactUsController(ContactUsService contactUsService) {
      this.contactUsService = contactUsService;
   }

   @PostMapping(path = "/")
   @ResponseStatus(HttpStatus.CREATED)
   public ContactUsResponse create(@Validated @RequestBody ContactUsRequest contactUsRequest, Locale locale) {

      Language language = getLanguage(locale);
      ContactUsResponse contactUsResponse = new ContactUsResponse();
      contactUsResponse.setDataRecaptchaExist(false);

      if (!contactUsRequest.getReCaptcha().isEmpty()) {
         AddContactUsRequest addContactUsRequest = setContactUsRequest(contactUsRequest, language);
         ContactUsBean contactUsBean = contactUsService.create(addContactUsRequest);

         contactUsResponse.setId(contactUsBean.getId());
         contactUsResponse.setDataRecaptchaExist(true);
      }

      return contactUsResponse;
   }

   private AddContactUsRequest setContactUsRequest(ContactUsRequest contactUsRequest, Language language){
      return AddContactUsRequest.builder()
              .name(contactUsRequest.getName())
              .emailAddress(contactUsRequest.getEmailAddress())
              .message(contactUsRequest.getMessage())
              .language(language)
              .build();
   }
}
