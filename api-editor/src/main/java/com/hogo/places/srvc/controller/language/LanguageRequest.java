package com.hogo.places.srvc.controller.language;

import com.hogo.places.srvc.core.Language;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
public class LanguageRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèçÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;
   private Language code;
   private boolean enabled;
}
