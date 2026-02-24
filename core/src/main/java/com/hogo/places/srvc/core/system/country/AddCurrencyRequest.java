package com.hogo.places.srvc.core.system.country;

import lombok.Data;

@Data
public class AddCurrencyRequest {
   private String id;
   private String name;
   private String code;
   private String symbol;
   private String iso;
   private boolean visible;
}
