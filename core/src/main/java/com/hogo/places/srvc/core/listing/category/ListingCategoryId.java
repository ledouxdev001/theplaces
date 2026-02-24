package com.hogo.places.srvc.core.listing.category;

import java.io.Serializable;
import java.util.Objects;

public class ListingCategoryId implements Serializable {
   private Long categoryId;
   private Long listingId;

   public Long getCategoryId() {
      return categoryId;
   }

   public void setCategoryId(Long categoryId) {
      this.categoryId = categoryId;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      ListingCategoryId that = (ListingCategoryId) o;
      return categoryId.equals(that.categoryId) && listingId.equals(that.listingId);
   }

   @Override
   public int hashCode() {
      return Objects.hash(categoryId, listingId);
   }
}
