package com.hogo.places.srvc.controller.edit.faq;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EditListingFaqDescriptionDto {
   private String question;
   private String answer;
   private Language language;
}
