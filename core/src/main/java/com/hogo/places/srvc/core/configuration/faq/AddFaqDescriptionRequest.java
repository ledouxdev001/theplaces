package com.hogo.places.srvc.core.configuration.faq;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddFaqDescriptionRequest {
   private Language language;
   private String question;
   private String answer;
}
