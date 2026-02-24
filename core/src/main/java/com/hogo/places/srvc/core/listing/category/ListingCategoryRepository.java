package com.hogo.places.srvc.core.listing.category;

import java.util.List;
import java.util.Optional;

public interface ListingCategoryRepository {
   ListingCategoryBean save(ListingCategoryBean listingCategoryBean);
   List<ListingCategoryBean> findAll();
   List<ListingCategoryBean> findByListingId(Long listingId);
   List<Long> findCategoryByListing(Long listingId);
   List<Long> findCategories(Long listingId);
   void deleteByListingIdAndCategoryId(Long listingId, Long categoryId);
   Optional<ListingCategoryBean> findByListingIdAndCategoryId(Long listingId, Long categoryId);
   Optional<ListingCategoryBean> getDefaultCategory(Long listingId);
}
