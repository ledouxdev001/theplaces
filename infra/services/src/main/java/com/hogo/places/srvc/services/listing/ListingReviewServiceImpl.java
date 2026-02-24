package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import com.hogo.places.srvc.core.listing.rating.ListingRatingBean;
import com.hogo.places.srvc.core.listing.rating.ListingRatingRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ListingReviewServiceImpl implements ListingReviewService {

   private ListingReviewRepository listingReviewRepository;
   private ListingRatingRepository listingRatingRepository;
   private ListingBadgeRepository listingBadgeRepository;

   public ListingReviewServiceImpl(ListingReviewRepository listingReviewRepository, ListingRatingRepository listingRatingRepository, ListingBadgeRepository listingBadgeRepository) {
      this.listingReviewRepository = listingReviewRepository;
      this.listingRatingRepository = listingRatingRepository;
      this.listingBadgeRepository = listingBadgeRepository;
   }

   @Override
   @Transactional
   public ListingReviewBean createReview(int rating, String message, Long userId,
                                         Long listingId, LocalDateTime createdAt, Long parentId) {
      ListingReviewBean listingReviewBean = new ListingReviewBean();
      listingReviewBean.setMessage(message);
      listingReviewBean.setListingId(listingId);
      listingReviewBean.setAuthorId(userId);
      listingReviewBean.setUserLocalDateTimeCreation(createdAt);
      listingReviewBean.setParentId(parentId);
      listingReviewBean.setStatus(ListingReviewStatus.ONLINE);
      listingReviewBean.setRating(parentId == null ? rating : 0);
      listingReviewBean = listingReviewRepository.save(listingReviewBean);

      ListingRatingBean listingRatingBean = listingRatingRepository.findByListingId(listingReviewBean.getListingId())
              .orElse(null);
      if(listingRatingBean == null) {
         listingRatingBean = new ListingRatingBean();
         listingRatingBean.setListingId(listingId);
      }

      BigDecimal result = listingReviewRepository.getRatingByListingId(listingId).get();

      listingRatingBean.setRating(result);
      listingRatingRepository.save(listingRatingBean);

         ListingBadgeBean listingBadgeBean = listingBadgeRepository.findByListingId(listingId).orElse(null);
         if(listingBadgeBean == null){
            listingBadgeBean = new ListingBadgeBean();
            listingBadgeBean.setListingId(listingId);
            listingBadgeBean.setReviewCount(0L);
            listingBadgeBean.setFavourites(0L);
         }
         listingBadgeBean.setReviewCount(listingBadgeBean.getReviewCount() + 1L);
         listingBadgeRepository.save(listingBadgeBean);

      return listingReviewBean;
   }

   @Override
   @Transactional
   public void removeReview(Long reviewId) {
      ListingReviewBean listingReviewBean = listingReviewRepository.findById(reviewId)
              .orElseThrow(() -> new ResourceNotFound("Review not found -> " + reviewId));
      listingReviewBean.setDeleted(true);
      listingReviewRepository.save(listingReviewBean);

      ListingRatingBean listingRatingBean = listingRatingRepository.findByListingId(listingReviewBean.getListingId()).get();
      BigDecimal result = listingReviewRepository.getRatingByListingId(listingReviewBean.getListingId()).orElse(null);
      listingRatingBean.setRating(result == null ? new BigDecimal(0) : result);
      listingRatingRepository.save(listingRatingBean);

      ListingBadgeBean listingBadgeBean = listingBadgeRepository.findByListingId(listingReviewBean.getListingId()).get();
      listingBadgeBean.setReviewCount(listingBadgeBean.getReviewCount() - 1L);
      listingBadgeRepository.save(listingBadgeBean);
   }

   @Override
   @Transactional(readOnly = true)
   public List<ListingReviewBean> getAllReviews(Long listingId) {
      return listingReviewRepository.findAvailableByListing(listingId);
   }

   @Override
   public BigDecimal getRatingByListingId(Long listingId) {
      Optional<BigDecimal> optional = listingReviewRepository.getRatingByListingId(listingId);
      if(optional.isEmpty())
         return BigDecimal.ZERO;
      return optional.get();
   }

   @Override
   @Transactional(readOnly = true)
   public Long count(Long listingId) {
      return listingReviewRepository.countByListingIdAndDeleted(listingId);
   }

   @Override
   public ListingReviewBean changeStatusToHidden(Long reviewId) {
      ListingReviewBean listingReviewBean = listingReviewRepository.findById(reviewId)
              .orElseThrow(() -> new ResourceNotFound("Review not found -> " + reviewId));
      listingReviewBean.setStatus(ListingReviewStatus.HIDDEN);

      return listingReviewRepository.save(listingReviewBean);
   }
}
