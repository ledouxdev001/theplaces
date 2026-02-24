package com.hogo.places.srvc.core.system.country;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "currencies")
@Entity(name = "currencies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CurrenciesBean {
   @Id
   private String id;
   private String name;
   private String code;
   private String symbol;
   private String iso;
   private Boolean visible;
}
