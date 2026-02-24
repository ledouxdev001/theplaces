package com.hogo.places.srvc.core.listing.location;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddListingLocationRequest {
   private String countryId;
   private Long stateId;
   private Long cityId;

   private String fullAddress;
   private String phoneNumber;
   private String website;
   private boolean hidden;
   private String emailAddress;
}
