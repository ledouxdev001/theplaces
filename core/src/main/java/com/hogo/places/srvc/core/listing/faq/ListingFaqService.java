package com.hogo.places.srvc.core.listing.faq;


import java.util.List;

public interface ListingFaqService {
   ListingFaqBean createFaq(Long listingId, Long actingUserId, List<UpdateListingFaqDescriptionRequest> faqDescriptions);

   ListingFaqBean saveFaq(Long listingId, Long actingUserId, Long faqId,
                          List<UpdateListingFaqDescriptionRequest> faqDescriptions);

   void deleteFaq(Long listingId, Long faqId, Long actingUserId);
}