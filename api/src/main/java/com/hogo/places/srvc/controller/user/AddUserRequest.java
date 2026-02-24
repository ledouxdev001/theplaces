package com.hogo.places.srvc.controller.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AddUserRequest {
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;
   @NotEmpty(message = "should not be empty.")
   private String password;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphabetic")
   @Length(min = 2, max = 25, message = "Length should be between 2 and 25")
   private String firstName;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphabetic")
   @Length(min = 2, max = 25, message = "Length should be between 2 and 25")
   private String lastName;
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

   public String getFirstName() {
      return firstName;
   }

   public void setFirstName(String firstName) {
      this.firstName = firstName;
   }

   public String getLastName() {
      return lastName;
   }

   public void setLastName(String lastName) {
      this.lastName = lastName;
   }

   public String getReCaptcha() {
      return reCaptcha;
   }

   public void setReCaptcha(String reCaptcha) {
      this.reCaptcha = reCaptcha;
   }
}
