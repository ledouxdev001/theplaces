package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingFaqRepository extends JpaRepository<ListingFaqBean, Long>, ListingFaqRepository {
}
