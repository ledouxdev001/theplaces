package com.hogo.places.srvc.controller.user;

public class CreateUserResponse {
   private boolean success;
   private boolean dataRecaptchaExist;

   public boolean isSuccess() {
      return success;
   }

   public void setSuccess(boolean success) {
      this.success = success;
   }

   public boolean isDataRecaptchaExist() {
      return dataRecaptchaExist;
   }

   public void setDataRecaptchaExist(boolean dataRecaptchaExist) {
      this.dataRecaptchaExist = dataRecaptchaExist;
   }
}
