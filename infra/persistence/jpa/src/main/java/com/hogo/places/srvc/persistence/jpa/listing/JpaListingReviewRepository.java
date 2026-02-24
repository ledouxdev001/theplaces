package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface JpaListingReviewRepository extends JpaRepository<ListingReviewBean, Long>, ListingReviewRepository {
   @Query("SELECT r FROM listing_reviews r " +
           "WHERE r.deleted = false and r.listingId = :listingId " +
           "ORDER BY r.creationDate DESC ")
   List<ListingReviewBean> findAvailableByListing(@Param("listingId") Long listingId);

   @Query("SELECT count(r) FROM listing_reviews r " +
           "WHERE r.deleted = false and r.listingId = :listingId ")
   Long countByListingIdAndDeleted(@Param("listingId") Long listingId);

   @Query("SELECT ROUND(AVG(lr.rating), 2) " +
           "FROM listing_reviews lr " +
           "WHERE lr.listingId = :listingId and lr.deleted = false and lr.rating >0")
   Optional<BigDecimal> getRatingByListingId (@Param("listingId") Long listingId);
}
