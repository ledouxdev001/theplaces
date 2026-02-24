package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.system.country.zone.TimeZoneRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UpdateCountryEditorRequest {
   private String id;
   private String code;
   private String alphaCode2;
   private String alphaCode3;
   private String nameFr;
   private String nameEn;
   private String dateFormat;
   private int timeFormat;
   private BigDecimal latitude;
   private BigDecimal longitude;
   private String defaultCurrencyId;
   private boolean enabled;
   private List<UpdateStateEditorRequest> stateEditors;
   private List<TimeZoneRequest> timeZones;
}
