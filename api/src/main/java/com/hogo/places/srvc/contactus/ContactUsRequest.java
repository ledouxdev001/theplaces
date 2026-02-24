package com.hogo.places.srvc.contactus;

import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

public class ContactUsRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String message;
   private String reCaptcha;


   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getMessage() {
      return message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public String getReCaptcha() {
      return reCaptcha;
   }

   public void setReCaptcha(String reCaptcha) {
      this.reCaptcha = reCaptcha;
   }
}
