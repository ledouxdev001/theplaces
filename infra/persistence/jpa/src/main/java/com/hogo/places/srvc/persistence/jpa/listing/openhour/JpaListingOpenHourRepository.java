package com.hogo.places.srvc.persistence.jpa.listing.openhour;

import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingOpenHourRepository extends JpaRepository<ListingOpenHourBean, Long>, ListingOpenHourRepository{
   @Query("SELECT l " +
           "FROM listing_open_hours l " +
           "WHERE l.day = :day and l.listingId = :listingId ")
   ListingOpenHourBean findListingOpenHourByDay(@Param("day") DayType day, @Param("listingId") Long listingId);
}
