package com.hogo.places.srvc.controller.listings.Dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListingFaqDto {
   private Long id;
   private List<ListingFaqDescriptionDto> descriptions;
}
