package com.hogo.places.srvc.controller.listings.Dto;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingFaqDescriptionDto {
   private String question;
   private String answer;
   private Language language;
}
