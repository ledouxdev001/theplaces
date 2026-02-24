package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingBadgeRepository extends JpaRepository<ListingBadgeBean, Long>, ListingBadgeRepository {
}
