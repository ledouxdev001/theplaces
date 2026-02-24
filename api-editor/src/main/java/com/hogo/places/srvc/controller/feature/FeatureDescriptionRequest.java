package com.hogo.places.srvc.controller.feature;

import com.hogo.places.srvc.core.Language;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Pattern;

public class FeatureDescriptionRequest {
   private Long id;
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù:,'.-ç]*$", flags = Pattern.Flag.CANON_EQ,
           message = "Not a valid mame.")
   @Length(min=2, max = 100, message = "Min length = 2, Max length = 100")
   private String name;
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù:,'.!?-ç]*$", flags = Pattern.Flag.CANON_EQ,
           message = "Not a valid description.")
   @Length(max = 500, message = "Max length = 500")
   private String description;
   private Language language;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getDescription() {
      return description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }
}
