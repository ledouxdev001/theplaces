package com.hogo.places.srvc.controller.listings.Dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetListingDetailsResponse {
   private Long id;
   private ListingStatus status;
   private ListingPricingDto pricing;
   private boolean allTimeOpened;
   private List<ListingDescriptionDto> descriptions;
   private List<ListingLocationDto> locations;
   private List<ListingFaqDto> faqs;
   private List<LightCategoryDto> categories;
   private List<OpenHoursDto> openHours;
   private List<ListingFeatureDto> features;
   private List<ListingSocialDto> socials;
   private List<ListingGalleryImage> images;
   private Long views;
   private AuthorInfoEditorDto authorInfo;
}
