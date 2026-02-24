package com.hogo.places.srvc.controller.configuration.country;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CityDto {

   private Long id;
   private String name;
   private String image;
   private Long listingCount;
   private boolean enabled;
}
