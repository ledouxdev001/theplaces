package com.hogo.places.srvc.controller.edit;

import com.hogo.places.srvc.controller.configuration.LightCategoryDto;
import com.hogo.places.srvc.controller.edit.faq.EditListingFaqDto;
import com.hogo.places.srvc.controller.edit.pricing.ListingPricingDto;
import com.hogo.places.srvc.controller.get.ListingFeatureDto;
import com.hogo.places.srvc.controller.get.ListingLocationDto;
import com.hogo.places.srvc.controller.get.ListingSocialDto;
import com.hogo.places.srvc.controller.get.OpenHoursDto;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class FullListing {
   private Long id;
   private ListingPricingDto pricing;
   private boolean allTimeOpened;
   private List<EditListingDescriptionDto> descriptions;
   private List<ListingLocationDto> locations;
   private List<EditListingFaqDto> faqs;
   private List<LightCategoryDto> categories;
   private List<OpenHoursDto> openHours;
   private List<ListingFeatureDto> features;
   private List<ListingSocialDto> socials;
   private List<ListingGalleryImage> images;
   private boolean myListing;
}
