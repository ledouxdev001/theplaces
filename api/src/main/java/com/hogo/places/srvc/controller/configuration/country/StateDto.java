package com.hogo.places.srvc.controller.configuration.country;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class StateDto {
   private Long id;
   private String name;
   private List<CityDto> towns;
   private boolean enabled;
}
