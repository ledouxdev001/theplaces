package com.hogo.places.srvc.controller.newslettercontacts;

public class NewsLetterContactResponse {
   private Long id;
   private boolean dataRecaptchaExist;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public boolean isDataRecaptchaExist() {
      return dataRecaptchaExist;
   }

   public void setDataRecaptchaExist(boolean dataRecaptchaExist) {
      this.dataRecaptchaExist = dataRecaptchaExist;
   }
}
