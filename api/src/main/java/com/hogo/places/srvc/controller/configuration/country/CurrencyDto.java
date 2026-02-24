package com.hogo.places.srvc.controller.configuration.country;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CurrencyDto {
   private String id;
   private String name;
   private String code;
   private String symbol;
   private boolean enabled;
}
