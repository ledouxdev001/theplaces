package com.hogo.places.srvc.controller.get.listing.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetListingsSearchResponse {
  private Long totalItems;
  private int totalPages;
  private Set<ListingSearchDto> listings;
  private int currentPage;
}
