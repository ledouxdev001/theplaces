package com.hogo.places.srvc.controller.get;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.edit.pricing.ListingPricingDto;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ListingDto {
   private Long id;
   private boolean myListing;
   private String title;
   private BigDecimal rating;
   private Long views;
   private boolean favourite;
   private ListingPricingDto pricing;
   private String image;
   private String description;
   private String tagLine;
   private String opCl;
   private boolean allTimeOpened;
   private Long reviewCount;
   private List<String> badges;
   private List<String> tags;
   private List<LightCategoryDto> categories;
   private List<ListingLocationDto> locations;
   private List<ListingFeatureDto> features;
   private List<ListingFaqDto> faqs;
   private List<OpenHoursDto> openHours;
   private List<ListingSocialDto> socials;
   private List<ListingGalleryImage> images;
}
