package com.hogo.places.srvc.persistence.jpa.listing.listingcategory;

import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryId;
import com.hogo.places.srvc.core.listing.category.ListingCategoryRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaListingCategoryRepository extends JpaRepository<ListingCategoryBean, ListingCategoryId>, ListingCategoryRepository {
   @Query("SELECT lc.categoryId " +
           "FROM listing_categories lc " +
           "WHERE lc.listingId = :listingId")
   List<Long> findCategoryByListing(@Param("listingId") Long listingId);

   @Query("SELECT lc.categoryId FROM  listing_categories lc WHERE lc.listingId = :listingId ")
   List<Long> findCategories(@Param("listingId") Long listingId);

   @Query("SELECT lc " +
           "FROM listing_categories lc " +
           "WHERE lc.listingId = :listingId and lc.defaultCategory = true")
   Optional<ListingCategoryBean> getDefaultCategory(@Param("listingId") Long listingId);
}
