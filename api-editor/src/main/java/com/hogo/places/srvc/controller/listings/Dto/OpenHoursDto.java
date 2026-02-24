package com.hogo.places.srvc.controller.listings.Dto;

import com.hogo.places.srvc.core.listing.openhour.DayType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpenHoursDto {
   private static final long serialVersionIUD = 1L;

   private Long id;
   private DayType day;
   //private boolean allTimeOpened;
   private boolean closed;
   private String openingHour;
   private String closingHour;
}
