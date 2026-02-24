package com.hogo.places.srvc.persistence.jpa.listing.feature;

import com.hogo.places.srvc.core.listing.feature.ListingFeatureBean;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingFeatureRepository extends JpaRepository<ListingFeatureBean, Long>, ListingFeatureRepository {

}
