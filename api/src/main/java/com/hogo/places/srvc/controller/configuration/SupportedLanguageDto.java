package com.hogo.places.srvc.controller.configuration;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class SupportedLanguageDto {
   private static final long serialVersionUID = 1L;
   private String code;
   private String name;
}
