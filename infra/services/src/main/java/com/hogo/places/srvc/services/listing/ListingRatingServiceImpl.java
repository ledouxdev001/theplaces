package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.rating.ListingRatingRepository;
import com.hogo.places.srvc.core.listing.rating.ListingRatingService;
import org.springframework.stereotype.Service;

@Service
public class ListingRatingServiceImpl implements ListingRatingService {
   private ListingRatingRepository listingRatingRepository;

   public ListingRatingServiceImpl(ListingRatingRepository listingRatingRepository) {
      this.listingRatingRepository = listingRatingRepository;
   }

   @Override
   public ListingRatingBean findByListingId(Long listingId) {
      return listingRatingRepository.findByListingId(listingId).orElse(null);
   }
}
