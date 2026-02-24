package com.hogo.places.srvc.controller.create.listingcategory;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
public class ListingCategoryRequest {
   private static final long serialVersionIUD = 1L;

   @NotNull
   private Long categoryId;
}
