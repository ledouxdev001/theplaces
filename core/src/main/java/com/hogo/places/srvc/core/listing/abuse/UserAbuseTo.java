package com.hogo.places.srvc.core.listing.abuse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserAbuseTo {
   private Long id;
   private String message;
   private ListingAbuseStatus status;
   private LocalDateTime create;
   private Long listingId;
   private String name;
}
