package com.hogo.places.srvc.controller.faq;

import lombok.Data;

import java.util.List;

@Data
public class FaqRequest {
   private int displayOrder;
   private List<FaqDescriptionRequest> descriptions;
}
