package com.hogo.places.srvc.core.listing.claim;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddListingClaimRequest {
   private Long listingId;
   private Long userId;
   private String message;
}
