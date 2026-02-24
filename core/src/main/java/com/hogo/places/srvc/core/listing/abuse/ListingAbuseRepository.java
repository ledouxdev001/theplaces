package com.hogo.places.srvc.core.listing.abuse;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ListingAbuseRepository {
   ListingAbuseBean saveAndFlush(ListingAbuseBean listingClaimBean);
   Optional<ListingAbuseBean> findByListingId(Long listingId);
   Optional<ListingAbuseBean> findByListingIdAndId(Long listingId, Long id);

   Page<ListingAbuseTo> search(Language language, String countryId, Long cityId, ListingAbuseStatus status,
                                 Pageable pageable);
   ListingAbuseTo getAbuse(Language language, Long abuseId);
   Optional<ListingAbuseBean> findById(Long id);
   ListingAbuseBean save(ListingAbuseBean listingAbuseBean);
   List<UserAbuseTo> getUserAbuses(Long userId, Language language);
}
