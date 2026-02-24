package com.hogo.places.srvc.controller.currency;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
public class CurrencyRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 6, message = "Length should be between 1 and 6")
   private String id;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 6, message = "Length should be between 1 and 6")
   private String code;

   @NotEmpty(message = "symbol of currency  is required")
   @Length(min = 1, max = 4, message = "Length should be between 1 and 4")
   private String symbol;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 6, message = "Length should be between 2 and 6")
   private String iso;
   private boolean visible;
}
