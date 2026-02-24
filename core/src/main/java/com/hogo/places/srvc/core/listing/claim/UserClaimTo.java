package com.hogo.places.srvc.core.listing.claim;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class UserClaimTo {
   private Long id;
   private String message;
   private ListingClaimStatus status;
   private LocalDateTime create;
   private Long listingId;
   private String name;
   private String fileProof;

   public UserClaimTo(Long id, String message, ListingClaimStatus status, LocalDateTime create, Long listingId,
                      String name, String fileProof) {
      this.id = id;
      this.message = message;
      this.status = status;
      this.create = create;
      this.listingId = listingId;
      this.name = name;
      this.fileProof = fileProof;
   }
}
