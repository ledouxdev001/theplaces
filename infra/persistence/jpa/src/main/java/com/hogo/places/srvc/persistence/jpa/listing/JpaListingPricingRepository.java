package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingPricingRepository extends JpaRepository<ListingPricingBean, Long>, ListingPricingRepository {
}
