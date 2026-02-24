package com.hogo.places.srvc.core.listing.claim;

import com.hogo.places.srvc.core.listing.ListingOwnershipTo;
import com.hogo.places.srvc.core.user.OwnerTo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ListingClaimTo {
   private Long id;
   private String message;
   private ListingClaimStatus status;
   private LocalDateTime create;
   private String fileProof;
   private ListingOwnershipTo listingOwnershipTo;
   private OwnerTo ownerTo;

   public ListingClaimTo(Long id, String message, ListingClaimStatus status, LocalDateTime create, String authorFileProof,
                         Long listingId, String listingTitle, Long userId, String userFirstName, String userLastName,
                         Long authorId, String authorFirstName, String authorLastName) {
      this.id = id;
      this.message = message;
      this.status = status;
      this.create = create;
      this.fileProof = authorFileProof;
      this.listingOwnershipTo = new ListingOwnershipTo(listingId, listingTitle, userId, userFirstName,  userLastName);
      this.ownerTo = new OwnerTo(authorId, authorFirstName, authorLastName);
   }

}
