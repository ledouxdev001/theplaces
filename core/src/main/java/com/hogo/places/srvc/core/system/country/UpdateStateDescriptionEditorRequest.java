package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UpdateStateDescriptionEditorRequest {
   private Long id;
   private Long stateId;
   private String name;
   private Language language;
}
