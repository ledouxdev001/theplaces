package com.hogo.places.srvc.controller.listings.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ListingLocationDto {
   private Long id;
   private String country;
   private Long state;
   private Long city;
   private String fullAddress;
   private String phoneNumber;
   private String emailAddress;
   private String website;
   private boolean hidden;
   private boolean defaultLocation;
}
