package com.hogo.places.srvc.controller.get.listing.search;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.edit.pricing.ListingPricingDto;
import com.hogo.places.srvc.controller.get.AuthorInfoDto;
import com.hogo.places.srvc.controller.get.ListingLocationDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ListingSearchDto {
   private Long id;
   private String opCl;
   private String title;
   private List<String> badges;
   private BigDecimal price;
   private ListingPricingDto pricing;
   private Long views;
   private boolean favourite;
   private BigDecimal rating;
   private List<LightCategoryDto> categories;
   private List<ListingLocationDto> locations;
   private LocalDateTime createdAt;
   private String image;
   private AuthorInfoDto authorInfo;
   private boolean myListing;
}
