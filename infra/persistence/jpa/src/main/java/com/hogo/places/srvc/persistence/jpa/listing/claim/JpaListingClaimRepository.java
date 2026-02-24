package com.hogo.places.srvc.persistence.jpa.listing.claim;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.claim.ListingClaimTo;
import com.hogo.places.srvc.core.listing.claim.UserClaimTo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaListingClaimRepository extends JpaRepository<ListingClaimBean, Long>, ListingClaimRepository {

   @Query( "SELECT DISTINCT " +
           " new com.hogo.places.srvc.core.listing.claim.ListingClaimTo(" +
           " lc.id, lc.message, lc.status, lc.creationDate, lc.fileProof, " +
           " l.id, ld.name, l.userId, ua.firstName, ua.lastName," +
           " u.id, u.firstName, u.lastName) " +
           "FROM listing_claims lc " +
           "INNER JOIN listings l ON l.id = lc.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN listing_locations loc ON l.id = loc.listingId " +
           "INNER JOIN users u ON u.id = lc.authorId " +
           "INNER JOIN users ua ON ua.id = l.userId " +
           "WHERE (:countryId is null or loc.countryId = :countryId) " +
           "AND (:language is null or ld.language = :language) " +
           "AND ((:status is null and lc.status IN ('NEW', 'IN_REVIEW', 'REVIEWED')) or lc.status =:status) " +
           "AND lc.deleted = false " +
           "AND (:cityId is null or loc.cityId = :cityId) ")
   Page<ListingClaimTo> search(@Param("language") Language language, @Param("countryId") String countryId,
                               @Param("cityId") Long cityId, @Param("status") ListingClaimStatus status,
                               Pageable pageable);
   @Query("SELECT " +
           " new com.hogo.places.srvc.core.listing.claim.ListingClaimTo(" +
           " lc.id, lc.message, lc.status, lc.creationDate, lc.fileProof, " +
           " l.id, ld.name, l.userId, ua.firstName, ua.lastName, " +
           " u.id, u.firstName, u.lastName) " +
           "FROM listing_claims lc " +
           "INNER JOIN listings l ON l.id = lc.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN users u ON u.id = lc.authorId " +
           "INNER JOIN users ua ON ua.id = l.userId " +
           "WHERE lc.id =:claimId " +
           "AND (:language is null or ld.language = :language) ")
   ListingClaimTo getClaim(@Param("claimId") Long claimId, @Param("language") Language language);


   @Query("SELECT DISTINCT " +
           " new com.hogo.places.srvc.core.listing.claim.UserClaimTo(" +
           " lc.id, lc.message, lc.status, lc.creationDate," +
           " l.id, ld.name, lc.fileProof ) " +
           "FROM listing_claims lc " +
           "INNER JOIN listings l ON l.id = lc.listingId " +
           "INNER JOIN listing_descriptions ld ON l.id = ld.listingId " +
           "INNER JOIN users u ON u.id = lc.authorId " +
           "WHERE lc.authorId =:userId " +
           "AND ld.language = :language " +
           "AND ((:status is null and lc.status NOT IN ('CLOSED')) or ( lc.status =:status or " +
           "lc.status NOT IN ('CLOSED'))) " +
           "AND lc.deleted = false ")
   List<UserClaimTo> getUserClaims(@Param("userId") Long userId, @Param("language") Language language,
                                   @Param("status") ListingClaimStatus status);
}
