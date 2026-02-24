package com.hogo.places.srvc.controller.edit.category;

import java.util.List;

public class EditListingCategoryRequest {
   List<Long> categories;

   public List<Long> getCategories() {
      return categories;
   }

   public void setCategories(List<Long> categories) {
      this.categories = categories;
   }
}
