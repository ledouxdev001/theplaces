package com.hogo.places.srvc.core.listing.category;

import javax.persistence.Column;
import javax.persistence.Entity;

import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "listing_categories")
@Table(name = "listing_categories")
@IdClass(ListingCategoryId.class)
public class ListingCategoryBean implements Serializable {
   private static final long serialVersionIUD = 1L;
   @Id
   @Column(name = "listing_id")
   private Long listingId;
   @Id
   @Column(name = "category_id")
   private Long categoryId;
   @Column(name = "default_category")
   private boolean defaultCategory;



   public Long getCategoryId() {
      return categoryId;
   }

   public boolean isDefaultCategory() {
      return defaultCategory;
   }

   public void setDefaultCategory(boolean defaultCategory) {
      this.defaultCategory = defaultCategory;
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
}
