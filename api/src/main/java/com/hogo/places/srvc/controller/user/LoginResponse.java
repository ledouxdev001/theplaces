package com.hogo.places.srvc.controller.user;

public class LoginResponse {
   private boolean success;
   private boolean dataRecaptchaExist;
   private String firstName;
   private String lastName;

   public boolean isSuccess() {
      return success;
   }

   public void setSuccess(boolean success) {
      this.success = success;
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

   public boolean isDataRecaptchaExist() {
      return dataRecaptchaExist;
   }

   public void setDataRecaptchaExist(boolean dataRecaptchaExist) {
      this.dataRecaptchaExist = dataRecaptchaExist;
   }
}
