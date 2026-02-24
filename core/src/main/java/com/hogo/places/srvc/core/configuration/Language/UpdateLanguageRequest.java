package com.hogo.places.srvc.core.configuration.Language;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateLanguageRequest {
   private String name;
   private Language code;
   private boolean enabled;
}
