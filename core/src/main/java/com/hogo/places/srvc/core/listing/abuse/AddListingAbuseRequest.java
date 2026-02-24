package com.hogo.places.srvc.core.listing.abuse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddListingAbuseRequest {
   private Long listingId;
   private Long userId;
   private String message;
}
