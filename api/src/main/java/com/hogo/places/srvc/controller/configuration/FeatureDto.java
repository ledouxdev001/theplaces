package com.hogo.places.srvc.controller.configuration;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class FeatureDto {
   private String id;
   private String icon;
   private String label;
   private boolean enabled;
}
