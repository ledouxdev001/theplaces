package com.hogo.places.srvc.controller.system.state;

import com.hogo.places.srvc.controller.system.state.city.CityEditorRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;

@Getter
@Setter
public class CountryStateEditorRequest {
   private static final long serialVersionUID = 1L;
   private Long id;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 48, message = "Length should be between 1 and 48")
   private String countryId;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 5, message = "Length should be between 1 and 5")
   private String code;
   private boolean enabled;
   private List<StateDescriptionRequest> descriptions;
   private List<CityEditorRequest> cityEditors;
}
