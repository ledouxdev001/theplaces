package com.hogo.places.srvc.core.newsletter;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddNewsLetterContactRequest {
   private String emailAddress;
   private Language language;
   private String httpReferer;
   private String hash;


   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }

   public String getHttpReferer() {
      return httpReferer;
   }

   public void setHttpReferer(String httpReferer) {
      this.httpReferer = httpReferer;
   }

   public String getHash() {
      return hash;
   }

   public void setHash(String hash) {
      this.hash = hash;
   }
}
