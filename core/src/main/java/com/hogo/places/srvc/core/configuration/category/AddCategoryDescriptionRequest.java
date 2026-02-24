package com.hogo.places.srvc.core.configuration.category;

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
public class AddCategoryDescriptionRequest {
   private Long id;
   private Long categoryId;
   private String name;
   private String description;
   private Language language;
}
