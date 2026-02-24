package com.hogo.places.srvc.controller.user.validator;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class CountryIdValidator implements ConstraintValidator<ValidCountryId, String>{
   @Override
   public boolean isValid(String value, ConstraintValidatorContext context) {
      return value.matches("^[a-zA-Z0-9-_]*$");
   }

   @Override
   public void initialize(ValidCountryId constraintAnnotation) {
   }
}
