package com.hogo.places.srvc.core.listing.abuse;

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
public class ListingAbuseTo {
   private Long id;
   private String message;
   private ListingAbuseStatus status;
   private LocalDateTime create;
   private ListingOwnershipTo listingOwnershipTo;
   private OwnerTo ownerTo;

   public ListingAbuseTo(Long id, String message, ListingAbuseStatus status, LocalDateTime create,
                         Long listingId, String listingTitle, Long userId, String userFirstName, String userLastName,
                         Long authorId, String authorFirstName, String authorLastName) {
      this.id = id;
      this.message = message;
      this.status = status;
      this.create = create;
      this.listingOwnershipTo = new ListingOwnershipTo(listingId, listingTitle, userId, userFirstName, userLastName);
      this.ownerTo = new OwnerTo(authorId, authorFirstName, authorLastName);
   }

}
