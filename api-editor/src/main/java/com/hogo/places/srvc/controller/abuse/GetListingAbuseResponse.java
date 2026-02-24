package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetListingAbuseResponse {
  private Long totalItems;
  private int totalPages;
  private List<ListingAbuseTo> abuses;
  private int currentPage;
}
