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
public class UpdateCityEditorRequest {
   private Long id;
   private Long stateId;
   private String image;
   private String code;
   private boolean enabled;
   private List<UpdateCityImageRequest> images;
   private List<UpdateCityDescriptionEditorRequest> descriptions;
}
