package com.hogo.places.srvc.controller.listings;

import com.hogo.places.srvc.controller.listings.Dto.ListingDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetListingResponse {
  private Long totalItems;
  private int totalPages;
  private List<ListingDto> listings;
  private int currentPage;
}
