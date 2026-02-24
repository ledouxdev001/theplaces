package com.hogo.places.srvc.controller.create;

import java.util.Objects;

public class CreateListingResponse {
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

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      CreateListingResponse that = (CreateListingResponse) o;
      return id == that.id;
   }

   @Override
   public int hashCode() {
      return Objects.hash(id);
   }
}
