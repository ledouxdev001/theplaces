package com.hogo.places.srvc.core.listing.faq;

import java.util.List;
import java.util.Optional;

public interface ListingFaqRepository {
   ListingFaqBean save(ListingFaqBean listingFaqBean);
   ListingFaqBean saveAndFlush(ListingFaqBean listingFaqBean);
   Optional<ListingFaqBean> findById(Long faqId);
   List<ListingFaqBean> findByListingId(Long listingId);
   void deleteById(Long faqId);
   List<ListingFaqBean> findAll();
}
