package com.hogo.places.srvc.controller.newslettercontacts;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

public class NewsLetterContactRequest {
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;
   private String reCaptcha;

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getReCaptcha() {
      return reCaptcha;
   }

   public void setReCaptcha(String reCaptcha) {
      this.reCaptcha = reCaptcha;
   }
}
