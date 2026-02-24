package com.hogo.places.srvc.core.listing.abuse;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ListingAbuseService {
   ListingAbuseBean create(AddListingAbuseRequest addListingAbuseRequest);

   Page<ListingAbuseTo> search(Language language, String countryId, Long cityId, ListingAbuseStatus status,
                                          Pageable pageable);
   ListingAbuseTo getAbuse(Language language, Long abuseId);
   ListingAbuseBean changeStatusToAccepted(Long id);
   List<UserAbuseTo> getUserAbuses(Long userId, Language language);
   void delete(Long listingId, Long abuseId);
   ListingAbuseBean findAbuse(Long abuseId);
   ListingAbuseBean changeStatusToInReview(Long id);
   ListingAbuseBean changeStatusToReviewed(Long id);
   ListingAbuseBean changeStatusToClosed(Long id);
}
