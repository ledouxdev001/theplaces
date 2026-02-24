package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeService;
import org.springframework.stereotype.Service;

@Service
public class ListingBadgeServiceImpl implements ListingBadgeService {
   private final ListingBadgeRepository listingBadgeRepository;

   public ListingBadgeServiceImpl(ListingBadgeRepository listingBadgeRepository) {
      this.listingBadgeRepository = listingBadgeRepository;
   }

   @Override
   public ListingBadgeBean get(Long listingId) {
      ListingBadgeBean listingBadgeBean = listingBadgeRepository.findByListingId(listingId).orElse(null);
      return listingBadgeBean;
   }
}
