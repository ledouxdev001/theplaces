package com.hogo.places.srvc.controller.edit.description;

import com.hogo.places.srvc.core.Language;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

public class EditListingDescriptionRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String description;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù'.,]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String tagLine;
   @Pattern(regexp = "^([a-zA-Z0-9]{2,14})?(,[a-zA-Z0-9]{2,14}){0,9}$", flags = Pattern.Flag.CANON_EQ,
           message = "should be alphanumeric, should have characters between 2 and 14 and a max number of 10 tags is accepted")
   private String tags;
   private Language language;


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

   public String getTagLine() {
      return tagLine;
   }

   public void setTagLine(String tagLine) {
      this.tagLine = tagLine;
   }

   public String getTags() {
      return tags;
   }

   public void setTags(String tags) {
      this.tags = tags;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }
}
