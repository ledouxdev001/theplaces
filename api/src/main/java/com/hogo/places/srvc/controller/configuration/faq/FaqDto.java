package com.hogo.places.srvc.controller.configuration.faq;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class FaqDto {
   private Long id;
   private int displayOrder;
   private String question;
   private String answer;
}
