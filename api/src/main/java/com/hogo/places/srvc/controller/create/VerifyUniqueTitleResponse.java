package com.hogo.places.srvc.controller.create;

public class VerifyUniqueTitleResponse {
   private boolean alreadyExist;


   public boolean isAlreadyExist() {
      return alreadyExist;
   }
   public void setAlreadyExist(boolean alreadyExist) {
      this.alreadyExist = alreadyExist;
   }
}
