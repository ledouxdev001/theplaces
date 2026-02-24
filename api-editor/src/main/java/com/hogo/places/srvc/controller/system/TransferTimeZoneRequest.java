package com.hogo.places.srvc.controller.system;


import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Getter
@Setter
public class TransferTimeZoneRequest {

   private Long id;

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 1, max = 48, message = "Length should be between 1 and 48")
   private String countryId;

   @Pattern(regexp = "^[a-zA-Z0-9]+\\/[a-zA-Z0-9]+$", flags = Pattern.Flag.CANON_EQ,
           message = "should be alphanumeric and separated by '/'")
   private String zoneName;

   private Integer gmtOffset;

   @Pattern(regexp = "^(UTC\\+[0-9]{2}\\:[0-9]{2})?$", flags = Pattern.Flag.CANON_EQ,
           message = "pattern example: 'UTC+04:30' ")
   private String gmtOffsetName;

   @Pattern(regexp = "^[A-Z]{0,3}$", flags = Pattern.Flag.CANON_EQ,
           message = "Three capital letter ")
   private String abbreviation;

   @Pattern(regexp = "^[a-zA-Z\\s]{0,255}$", flags = Pattern.Flag.CANON_EQ,
           message = "Three capital letter ")
   private String tzName;

   private boolean deleted;
}
