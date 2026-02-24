package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.AdvanceSearch;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.category.CategoryListingCount;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.system.country.CityListingCount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface JpaListingRepository extends JpaRepository<ListingBean, Long>, ListingRepository {

   @Query( "SELECT DISTINCT new com.hogo.places.srvc.core.listing.AdvanceSearch(l , lower(ld.name) as name, l.creationDate as published, " +
           "CASE " +
           "WHEN lp.maxPrice != null THEN DIV((lp.minPrice + lp.maxPrice),2) " +
           "ELSE lp.minPrice " +
           "END as price) " +
           "FROM listings l " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN listing_categories lc ON l.id = lc.listingId " +
           "INNER JOIN listing_locations loc ON l.id = loc.listingId " +
           "INNER JOIN listing_pricings lp ON l.id = lp.listingId " +
           "INNER JOIN listing_open_hours lh ON l.id = lh.listingId "+
           "LEFT JOIN listing_features lf ON l.id = lf.listingId " +
           "LEFT JOIN listing_ratings lr ON l.id = lr.listingId " +
           "WHERE loc.countryId = :countryId " +
           "AND l.deleted = false " +
           "AND l.status = 'ONLINE' "+
           "AND (:title is null or (ld.language != null and lower(ld.name) LIKE %:title%)) " +
           "AND (:categoryId is null or lc.categoryId = :categoryId) " +
           "AND (:cityId is null or loc.cityId = :cityId) "+
           "AND (:minPrice is null or lp.minPrice >= :minPrice) " +
           "AND (:maxPrice is null or lp.maxPrice <= :maxPrice and lp.minPrice >= :minPrice) " +
           "AND ((:features) is null or lf.featureId IN :features) " +
           "AND ((:ratings) is null or ROUND(lr.rating,1) IN :ratings) " +
           "AND (:opCl is null  or (lh.day = :day and lh.closed = false and lh.openingHour <= :time and lh.closingHour >= :time))")
   Page<AdvanceSearch> getAdvanceSearch(@Param("countryId") String countryId,
                                        @Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice,
                                        @Param("title") String title, @Param("categoryId") Long categoryId, @Param("cityId") Long cityId,
                                        @Param("features") Set<String> features, @Param("ratings") Set<BigDecimal> ratings, @Param("opCl") Boolean opCl,
                                        @Param("day") DayType day, @Param("time") String time, Pageable pageable);

   @Query( "SELECT DISTINCT l " +
           "FROM listings l " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN listing_categories lc ON l.id = lc.listingId " +
           "INNER JOIN listing_locations loc ON l.id = loc.listingId " +
           "WHERE (:countryId is null or loc.countryId = :countryId) " +
           "AND (:title is null or (lower(ld.name) LIKE %:title%)) " +
           "AND (:categoryId is null or lc.categoryId = :categoryId) " +
           "AND (:cityId is null or loc.cityId = :cityId) " +
           "AND (:status is null or l.status = :status) ")
   Page<ListingBean> getListings(@Param("countryId") String countryId,
                                 @Param("title") String title, @Param("categoryId") Long categoryId,
                                 @Param("cityId") Long cityId, @Param("status")ListingStatus status, Pageable pageable);


   @Query( "SELECT DISTINCT l " +
           "FROM listings l " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "WHERE l.userId = :userId " +
           "and (:status is null or l.status = :status) " +
           "and (:title is null or (lower(ld.name) LIKE %:title%)) ")
   Page<ListingBean> getUserListing(@Param("userId") Long userId,@Param("title") String title, @Param("status") ListingStatus status,Pageable pageable);

   @Query( "SELECT DISTINCT l " +
           "FROM listings l INNER JOIN listing_open_hours lh ON l.id = lh.listingId "+
           "WHERE lh.listingId =:listingId and lh.day = :day and lh.closed = false and lh.openingHour <= :time and lh.closingHour >= :time ")
   Optional<ListingBean> getOpCl(@Param("day") DayType day, @Param("time") String time, @Param("listingId") Long listingId);

   @Query("SELECT new com.hogo.places.srvc.core.listing.category.CategoryListingCount(lc.categoryId, count(lc.listingId)) " +
           "FROM listing_categories lc " +
           "INNER JOIN listing_locations loc ON lc.listingId = loc.listingId " +
           "INNER JOIN listings l ON lc.listingId = l.id " +
           "WHERE loc.countryId = :countryId " +
           "AND (:cityId is null or loc.cityId = :cityId) "+
           "AND l.status = 'ONLINE' " +
           "AND l.deleted = false " +
           "AND l.enabled = true " +
           "GROUP BY lc.categoryId")
   List<CategoryListingCount> getListingCountPerCategory(@Param("countryId") String countryId, @Param("cityId") Long cityId);

   @Query("SELECT new com.hogo.places.srvc.core.system.country.CityListingCount(loc.cityId, count(loc.listingId)) " +
           "FROM listing_locations loc " +
           "INNER JOIN listings l ON l.id = loc.listingId " +
           "WHERE l.status = 'ONLINE' " +
           "AND l.enabled = true " +
           "AND l.deleted = false " +
           "GROUP BY loc.cityId")
   List<CityListingCount> getListingCountPerCity();

   @Query("SELECT DISTINCT l " +
           "FROM listings l " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "WHERE lower(ld.name) =:title " +
           "AND l.deleted = false")
   Optional<ListingBean> findByTitleAndLanguage(@Param("title") String title);
}
