package com.hogo.places.srvc.core.listing.image;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ListingGalleryImage {
   private Long id;
   private String image;
   private boolean defaultImage;

   public ListingGalleryImage(Long id, boolean defaultImage) {
      this.id = id;
      this.defaultImage = defaultImage;
   }
}
