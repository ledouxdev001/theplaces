package com.hogo.places.srvc.controller.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginRequest {
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;
   @NotEmpty
   private String password;
   private String reCaptcha;


   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getPassword() {
      return password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getReCaptcha() {
      return reCaptcha;
   }

   public void setReCaptcha(String reCaptcha) {
      this.reCaptcha = reCaptcha;
   }
}
