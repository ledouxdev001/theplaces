package com.hogo.places.srvc.controller.create;

import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialType;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class MediaIdValueValidator implements ConstraintValidator<ValidMediaIdValue, ListingSocialRequest> {

   @Override
   public void initialize(ValidMediaIdValue constraintAnnotation) {

   }

   @Override
   public boolean isValid(ListingSocialRequest value, ConstraintValidatorContext context) {
      String mediaId = value.getMediaId();
      return mediaId.equals("")
              || mediaId.equals(ListingSocialType.FACEBOOK.getType())
              || mediaId.equals(ListingSocialType.TWITTER.getType())
              || mediaId.equals(ListingSocialType.INSTAGRAM.getType())
              || mediaId.equals(ListingSocialType.LINKEDIN.getType())
              || mediaId.equals(ListingSocialType.YOUTUBE.getType())
              || mediaId.equals(ListingSocialType.TIKTOK.getType());
   }
}
