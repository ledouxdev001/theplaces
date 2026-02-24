package com.hogo.places.srvc.controller.edit.faq;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class EditListingFaqRequest {
   private Long faqId;
   private List<EditListingFaqDescriptionRequest> faqDescriptions;
}
