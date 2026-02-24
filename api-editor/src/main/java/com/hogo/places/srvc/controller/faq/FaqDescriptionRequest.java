package com.hogo.places.srvc.controller.faq;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FaqDescriptionRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù:,'.?-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String question;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù:,'.?-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String answer;
   private Language language;
}
