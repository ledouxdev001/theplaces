package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.rating.ListingRatingRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingRatingRepository extends JpaRepository<ListingRatingBean, Long>, ListingRatingRepository {
}
