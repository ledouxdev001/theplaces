package com.hogo.places.srvc.controller.listings.Dto;

import com.hogo.places.srvc.core.listing.ListingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ListingDto {
   private Long id;
   private String title;
   private String category;
   private String country;
   private String city;
   private ListingStatus status;
   private Long views;
}
