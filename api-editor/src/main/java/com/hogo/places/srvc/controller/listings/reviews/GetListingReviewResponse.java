package com.hogo.places.srvc.controller.listings.reviews;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetListingReviewResponse {
   private List<ListingReviewDto> reviews;
}
