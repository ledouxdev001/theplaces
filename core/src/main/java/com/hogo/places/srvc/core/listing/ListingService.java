package com.hogo.places.srvc.core.listing;


import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.location.AddListingLocationRequest;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ListingService {
   ListingBean create(AddListingRequest addListingRequest, AddListingLocationRequest addListingLocationRequest,
                      List<AddListingSocialRequest> addSocials);

   ListingBean findListing(Long listingId);
   Map<Long, Long> getListingCountPerCategory(String countryId, Long cityId);
   ListingBean updateListingDescriptions(Long listingId,  Long actingUserId,
                                         UpdateListingDescriptionRequest updateListingDescriptionRequest);

   ListingBean disable(Long listingId);
   ListingBean enable(Long listingId);

   ListingBean ChangeStatusToOnline(Long listingId);
   ListingBean ChangeStatusToInReview(Long listingId);

   ListingBean submitListing(Long listingId, Long userId);
   ListingBean cancelSubmissionListing(Long listingId, Long userId);

   boolean checkIfTitleAlreadyExist(String title);
   Map<Long, Long> getListingCountPerCity();

   ListingBean changeStatusToRejected(Long listingId);

   List<ListingBean> findByUserId(Long userId);

   Page<ListingBean> getAdvanceSearch(Language language, String countryId,
                                      BigDecimal minPrice, BigDecimal maxPrice,
                                      String title, Long categoryId, Long cityId, Set<String> features,
                                      Set<BigDecimal> ratings, Boolean opCl, DayType day, String time, Pageable pageable);

   Page<ListingBean> getListings(String countryId,
                                 String title, Long categoryId, Long cityId,
                                 ListingStatus status, Pageable pageable);

   ListingBean getOpCl(DayType day, String time, Long listingId);

   void saveView(Long listingId, Long lastNumberOfView);
   void  delete(Long listingId, Long ownerId);
   void setUserAsListingAuthor(Long listingId, Long userId, Long claimId);
   Page<ListingBean> getUserListing(Long userId, String title, ListingStatus status, Pageable pageable);
}
