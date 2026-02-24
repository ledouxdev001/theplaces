package com.hogo.places.srvc.controller.get;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListingFaqDto {
   private Long id;
   private String question;
   private String answer;
}
