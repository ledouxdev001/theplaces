package com.hogo.places.srvc.core.system.country;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UpdateStateEditorRequest {
   private Long id;
   private String countryId;
   private String code;
   private boolean enabled;
   private List<UpdateStateDescriptionEditorRequest> descriptions;
   private List<UpdateCityEditorRequest> cityEditors;
}
