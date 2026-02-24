package com.hogo.places.srvc.controller.create;

import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class MediaUrlValidator implements ConstraintValidator<ValidMediaUrl, ListingSocialRequest> {

   @Override
   public void initialize(ValidMediaUrl constraintAnnotation) {

   }

   @Override
   public boolean isValid(ListingSocialRequest value, ConstraintValidatorContext context) {
      boolean result = false;
      String domain = "com";
      String mediaId = value.getMediaId();
      String mediaUrl = value.getUrl();
      String regexUrl = "^https?:\\/\\/(?:www\\.)?"+mediaId+"\\."+domain+"\\b(?:[a-zA-Z0-9\\/]*)$";
      if(!mediaUrl.isBlank()){
         result = mediaUrl.matches(regexUrl);
      }else {
         result = true;
      }
      return result;
   }
}
