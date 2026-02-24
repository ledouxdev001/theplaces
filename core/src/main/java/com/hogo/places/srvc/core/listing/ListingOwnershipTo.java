package com.hogo.places.srvc.core.listing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ListingOwnershipTo {

   private Long id;
   private String name;
   private Long ownerId;
   private String ownerFirstName;
   private String ownerLastName;
}
