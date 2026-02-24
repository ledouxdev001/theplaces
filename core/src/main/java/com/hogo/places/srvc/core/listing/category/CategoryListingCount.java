package com.hogo.places.srvc.core.listing.category;

public class CategoryListingCount {
   private Long categoryId;
   private Long listingCount;

   public CategoryListingCount(Long categoryId, Long listingCount) {
      this.categoryId = categoryId;
      this.listingCount = listingCount;
   }

   public Long getCategoryId() {
      return categoryId;
   }

   public Long getListingCount() {
      return listingCount;
   }
}
