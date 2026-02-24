package com.hogo.places.srvc.core.listing.claim;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ListingClaimRepository {
   Optional<ListingClaimBean> findById(Long id);
   ListingClaimBean saveAndFlush(ListingClaimBean listingClaimBean);
   ListingClaimBean save(ListingClaimBean listingClaimBean);
   Optional<ListingClaimBean> findByListingId(Long listingId);
   Optional<ListingClaimBean> findByListingIdAndId(Long listingId, Long id);

   Page<ListingClaimTo> search(Language language, String countryId, Long cityId, ListingClaimStatus status,
                               Pageable pageable);
   ListingClaimTo getClaim(Long claimId, Language language);
   List<UserClaimTo> getUserClaims(Long userId, Language language, ListingClaimStatus claimStatus);
}
