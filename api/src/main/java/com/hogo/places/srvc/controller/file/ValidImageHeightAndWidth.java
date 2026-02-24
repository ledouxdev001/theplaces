package com.hogo.places.srvc.controller.file;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {ImageHeightAndWidthValidator.class})
public @interface ValidImageHeightAndWidth {

   String message() default "Only 670 x 440 images are accepted";

   Class<?>[] groups() default {};

   Class<? extends Payload>[] payload() default {};
}
