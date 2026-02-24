package com.hogo.places.srvc.controller.system.state.city;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;

@Getter
@Setter
public class CityEditorRequest {
   private static final long serialVersionUID = 1L;

   private Long id;
   private Long stateId;
   private String image;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 5, message = "Length should be between 1 and 5")
   private String code;
   private boolean enabled;
   private List<CityImageRequest> images;
   private List<CityDescriptionRequest> descriptions;
}
