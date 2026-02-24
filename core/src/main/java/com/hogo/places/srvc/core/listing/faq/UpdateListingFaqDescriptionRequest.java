package com.hogo.places.srvc.core.listing.faq;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateListingFaqDescriptionRequest {
   private String question;
   private String answer;
   private Language language;
}
