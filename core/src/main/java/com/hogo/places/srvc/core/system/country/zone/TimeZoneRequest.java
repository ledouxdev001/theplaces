package com.hogo.places.srvc.core.system.country.zone;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TimeZoneRequest {

   private Long id;
   private String countryId;

   private String zoneName;

   private Integer gmtOffset;

   private String gmtOffsetName;

   private String abbreviation;

   private String tzName;

   private boolean deleted;
}
