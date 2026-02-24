package com.hogo.places.srvc.controller.category;

import com.hogo.places.srvc.core.Language;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Getter
@Setter
public class CategoryDescriptionEditorRequest {
   private Long id;
   private Long categoryId;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z\\s&]*$", flags = Pattern.Flag.CANON_EQ, message = "Only alpha characters are accepted.")
   @Length(min = 2, max = 255, message = "Name's length should be between 2 and 255")
   private String name;
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(max = 500, message = "Description's max length is 500")
   private String description;
   private Language language;
}
