package com.hogo.places.srvc.controller.configuration.faq;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetFaqDtos {
   private List<FaqDto> faqs;
}
