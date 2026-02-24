package com.hogo.places.srvc.services.listing;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.hogo.places.srvc.core.listing.rating.ListingRatingRepository;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewStatus;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewRepository;

@ExtendWith(MockitoExtension.class)
public class ListingReviewServiceImplTest implements WithAssertions {

   @Mock
   private ListingReviewRepository listingReviewRepository;
   @Mock
   private ListingRatingRepository listingRatingRepository;
   
   private ListingReviewServiceImpl listingReviewService;

   @Captor
   private ArgumentCaptor<ListingReviewBean> listingReviewBeanCaptor;

   private static  final Long USER_ID = 1L;
   private static  final Long LISTING_ID= 2L;
   private static  final String MESSAGE = "Great Experience!";
   private static  final LocalDateTime createdAt = LocalDateTime.now();
   private static  final Long PARENT_ID = null;
   private static final int RATING = 5;
   private static final Long REVIEW_ID = 1L;

   @BeforeEach
   public void setup() {
      listingReviewService = new ListingReviewServiceImpl(listingReviewRepository, listingRatingRepository, null);
   }

   @Test
   public void testCreateReview() {
      //arrange

      //listing
      ListingReviewBean expectedListingReviewBean = new ListingReviewBean();
      expectedListingReviewBean.setId(REVIEW_ID);
      expectedListingReviewBean.setMessage(MESSAGE);
      expectedListingReviewBean.setListingId(LISTING_ID);
      expectedListingReviewBean.setAuthorId(USER_ID);
      expectedListingReviewBean.setUserLocalDateTimeCreation(createdAt);
      expectedListingReviewBean.setCreationDate(LocalDateTime.now());
      expectedListingReviewBean.setRating(PARENT_ID == null ? 0 : RATING);
      expectedListingReviewBean.setParentId(PARENT_ID);

      when(listingReviewRepository.save(any(ListingReviewBean.class))).thenReturn(expectedListingReviewBean);

      //act
      ListingReviewBean actualListingReviewBean = listingReviewService.createReview(RATING, MESSAGE, USER_ID, LISTING_ID, createdAt, PARENT_ID);

      //assert
      assertThat(actualListingReviewBean.getId()).isEqualTo(REVIEW_ID);
      verify(listingReviewRepository).save(listingReviewBeanCaptor.capture());
      ListingReviewBean capturedListingReviewBean = listingReviewBeanCaptor.getValue();
      assertThat(capturedListingReviewBean.getListingId()).isEqualTo(expectedListingReviewBean.getListingId());
      assertThat(capturedListingReviewBean.getMessage()).isEqualTo(expectedListingReviewBean.getMessage());
   }

   @Test
   public void testRemoveReview() {
      Long reviewId = 3L;

      ListingReviewBean listingReviewBean = new ListingReviewBean();
      listingReviewBean.setId(reviewId);

      when(listingReviewRepository.findById(reviewId)).thenReturn(java.util.Optional.of(listingReviewBean));
      when(listingReviewRepository.save(any(ListingReviewBean.class))).thenReturn(listingReviewBean);

      listingReviewService.removeReview(reviewId);

      verify(listingReviewRepository).save(listingReviewBeanCaptor.capture());
      ListingReviewBean capturedListingReviewBean = listingReviewBeanCaptor.getValue();
      assertThat(capturedListingReviewBean.isDeleted()).isEqualTo(true);
   }

   @Test
   public void testGetAllReviews() {
      List<ListingReviewBean> expectedListingReviewBeanList = new ArrayList<>();

      ListingReviewBean listingReviewBean1 = new ListingReviewBean();
      listingReviewBean1.setId(1L);
      expectedListingReviewBeanList.add(listingReviewBean1);

      ListingReviewBean listingReviewBean2 = new ListingReviewBean();
      listingReviewBean2.setId(2L);
      expectedListingReviewBeanList.add(listingReviewBean2);

      when(listingReviewRepository.findAvailableByListing(LISTING_ID)).thenReturn(expectedListingReviewBeanList);

      List<ListingReviewBean> actualListingReviewBeanList = listingReviewService.getAllReviews(LISTING_ID);

      assertThat(actualListingReviewBeanList).isEqualTo(expectedListingReviewBeanList);
   }

   @Test
   public void shouldReturnSuccessWhenChangeStatusToHidden(){
      Long reviewId = 3L;

      ListingReviewBean listingReviewBean = new ListingReviewBean();
      listingReviewBean.setId(reviewId);
      listingReviewBean.setStatus(ListingReviewStatus.HIDDEN);
      when(listingReviewRepository.findById(anyLong())).thenReturn(java.util.Optional.of(listingReviewBean));
      when(listingReviewRepository.save(any(ListingReviewBean.class))).thenReturn(listingReviewBean);

      ListingReviewBean actualListingReviewBean = listingReviewService.changeStatusToHidden(reviewId);

      assertThat(actualListingReviewBean).isNotNull();
      verify(listingReviewRepository).save(listingReviewBeanCaptor.capture());
      assertThat(listingReviewBeanCaptor.getValue().getStatus()).isEqualTo(ListingReviewStatus.HIDDEN);
   }
}
