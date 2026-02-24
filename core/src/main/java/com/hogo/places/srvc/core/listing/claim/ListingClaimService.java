package com.hogo.places.srvc.core.listing.claim;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ListingClaimService {
   ListingClaimBean create(AddListingClaimRequest addListingClaimRequest);

   Page<ListingClaimTo> search(Language language, String countryId, Long cityId, ListingClaimStatus status,
                               Pageable pageable);
   ListingClaimTo get(Long claimId, Language language);
   List<UserClaimTo> getUserClaims(Long userId, Language language, ListingClaimStatus status);
   ListingClaimBean createFile(Long claimId, String imageLink);
   void delete(Long listingId, Long claimId);
   ListingClaimBean changeStatusToInReview(Long claimId);
   ListingClaimBean changeStatusToClosed(Long claimId);
   ListingClaimBean changeStatusToReviewed(Long claimId);
}
