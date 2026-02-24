package com.hogo.places.srvc.core.listing.category;

import java.util.List;
import java.util.Set;

public interface ListingCategoryService {
   void save(Long listingId, Long actingUserId, Set<Long> categoryIds);

   List<ListingCategoryBean> getListingCategories(Long listingId);

   void delete(Long listingId, Long actingUserId, Long categoryId);

   ListingCategoryBean setAsDefault(Long listingId, Long actingUserId, Long categoryId);
   ListingCategoryBean getDefaultCategory(Long listingId);
}
