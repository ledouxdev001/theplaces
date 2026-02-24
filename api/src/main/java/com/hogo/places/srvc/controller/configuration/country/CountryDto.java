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
public class CountryDto {
   private String id;
   private String dialCode;
   private String name;
   private boolean hasState;
   private List<StateDto> states;
   private boolean enabled;
}