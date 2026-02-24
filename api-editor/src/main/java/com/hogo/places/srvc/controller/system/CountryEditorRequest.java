package com.hogo.places.srvc.controller.system;

import com.hogo.places.srvc.controller.system.state.CountryStateEditorRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class CountryEditorRequest {
   private static final long serialVersionUID = 1L;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 48, message = "Length should be between 1 and 48")
   private String id;
   @NotEmpty
   @Pattern(regexp = "^[0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be numeric")
   @Length(min = 1, max = 3, message = "Length should be between 1 and 3")
   private String code;
   @NotEmpty
   @Pattern(regexp = "^[A-Z]*$", flags = Pattern.Flag.CANON_EQ, message = "should be uppercase letter")
   @Length(min = 1, max = 2, message = "Length should be between 1 and 2")
   private String alphaCode2;
   @Pattern(regexp = "^[a-zA-Z]*$", flags = Pattern.Flag.CANON_EQ, message = "should be letter")
   @Length(min = 1, max = 3, message = "Length should be between 1 and 3")
   private String alphaCode3;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s-ÉÈéèçàêÊîÎûÛùÙ']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String nameFr;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s-']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String nameEn;
   private String dateFormat;
   private int timeFormat;
   private BigDecimal latitude;
   private BigDecimal longitude;
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 6, message = "Length should be between 1 and 6")
   private String defaultCurrencyId;
   private boolean enabled;
   private List<CountryStateEditorRequest> stateEditors;
   private List<TransferTimeZoneRequest> timeZones;
}
