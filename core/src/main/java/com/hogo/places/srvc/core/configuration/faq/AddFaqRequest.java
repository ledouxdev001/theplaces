package com.hogo.places.srvc.core.configuration.faq;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddFaqRequest {
   private int displayOrder;
   private List<AddFaqDescriptionRequest> descriptions;
}
