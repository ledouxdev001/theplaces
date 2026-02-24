package com.hogo.places.srvc.controller.system.state.city;

import com.hogo.places.srvc.core.Language;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Getter
@Setter
public class CityDescriptionRequest {
   private static final long serialVersionUID = 1L;

   private Long id;
   private Long cityId;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s-ÉÈéèçàêÊîÎûÛùÙ']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;
   private Language language;
}
