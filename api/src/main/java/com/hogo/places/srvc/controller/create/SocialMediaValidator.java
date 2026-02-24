package com.hogo.places.srvc.controller.create;

import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class SocialMediaValidator implements ConstraintValidator<ValidSocialMedia, ListingSocialRequest> {

   @Override
   public void initialize(ValidSocialMedia constraintAnnotation) {

   }

   @Override
   public boolean isValid(ListingSocialRequest value, ConstraintValidatorContext context) {
      boolean result;
      String uRL = value.getUrl();
      String mediaId = value.getMediaId();

      if(mediaId.isBlank()){
         if(!uRL.isBlank()){
            result = false;
         }else{
            result = true;
         }
      }else{
         if(!uRL.isBlank()){
            result = true;
         }else{
            result = false;
         }
      }
      return result;
   }
}
