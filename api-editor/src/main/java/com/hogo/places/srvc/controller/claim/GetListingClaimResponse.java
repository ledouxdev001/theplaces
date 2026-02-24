package com.hogo.places.srvc.controller.claim;

import com.hogo.places.srvc.core.listing.claim.ListingClaimTo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetListingClaimResponse {
  private Long totalItems;
  private int totalPages;
  private List<ListingClaimTo> claims;
  private int currentPage;
}
