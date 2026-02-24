package com.hogo.places.srvc.controller.user.validator;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UserNameValidator implements ConstraintValidator<ValidNameValue, String> {
   @Override
   public void initialize(ValidNameValue constraintAnnotation) {
   }

   @Override
   public boolean isValid(String value, ConstraintValidatorContext context) {
      String regexUrl = "^[a-zA-Z\\s']*$";
      return value != null ? value.matches(regexUrl) : true;
   }
}
