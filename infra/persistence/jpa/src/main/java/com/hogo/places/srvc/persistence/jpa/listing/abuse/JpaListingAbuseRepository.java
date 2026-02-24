package com.hogo.places.srvc.persistence.jpa.listing.abuse;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
import com.hogo.places.srvc.core.listing.abuse.UserAbuseTo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaListingAbuseRepository extends JpaRepository<ListingAbuseBean, Long>, ListingAbuseRepository {

   @Query( "SELECT DISTINCT " +
           " new com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo(" +
           " la.id, la.message, la.status, la.creationDate,  " +
           " l.id, ld.name, l.userId, ua.firstName, ua.lastName, " +
           " u.id, u.firstName, u.lastName) " +
           "FROM listing_abuses la " +
           "INNER JOIN listings l ON l.id = la.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN listing_locations loc ON l.id = loc.listingId " +
           "INNER JOIN users u ON u.id = la.authorId " +
           "INNER JOIN users ua ON ua.id = l.userId " +
           "WHERE (:countryId is null or loc.countryId = :countryId) " +
           "AND (:language is null or ld.language = :language) " +
           "AND (:status is null or la.status = :status) " +
           "AND (:cityId is null or loc.cityId = :cityId) ")
   Page<ListingAbuseTo> search(@Param("language") Language language, @Param("countryId") String countryId,
                               @Param("cityId") Long cityId, @Param("status") ListingAbuseStatus status,
                               Pageable pageable);

   @Query( "SELECT " +
           " new com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo(" +
           " la.id, la.message, la.status, la.creationDate,  " +
           " l.id, ld.name, l.userId, ua.firstName, ua.lastName, " +
           " u.id, u.firstName, u.lastName) " +
           "FROM listing_abuses la " +
           "INNER JOIN listings l ON l.id = la.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN users u ON u.id = la.authorId " +
           "INNER JOIN users ua ON ua.id = l.userId " +
           "WHERE la.id = :abuseId " +
           "AND la.deleted = false " +
           "AND ld.language = :language ")
   ListingAbuseTo getAbuse(@Param("language") Language language, @Param("abuseId") Long abuseId);

   @Query("SELECT DISTINCT " +
           " new com.hogo.places.srvc.core.listing.abuse.UserAbuseTo(" +
           " la.id, la.message, la.status, la.creationDate,  " +
           " l.id, ld.name) " +
           "FROM listing_abuses la " +
           "INNER JOIN listings l ON l.id = la.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN users u ON u.id = la.authorId " +
           "WHERE la.authorId = :userId " +
           "AND la.deleted = false " +
           "AND ld.language = :language ")
   List<UserAbuseTo> getUserAbuses(@Param("userId") Long userId, @Param("language") Language language);
}
