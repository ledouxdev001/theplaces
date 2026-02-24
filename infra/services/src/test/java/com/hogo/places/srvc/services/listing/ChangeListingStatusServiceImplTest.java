package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChangeListingStatusServiceImplTest implements WithAssertions {
   @Mock
   private ListingRepository listingRepository;
   @Mock
   private ListingPricingRepository listingPricingRepository;
   private ListingServiceImpl listingService;
   private Long LISTING_ID = 1L;
   private static final Long USER_ID = 1L;
   @Captor
   private ArgumentCaptor<ListingBean> listingBeanArgumentCaptor;

   @BeforeEach
   void setUp() {
      listingService = new ListingServiceImpl(listingRepository, listingPricingRepository, null);
   }

   @Test
   void ShouldReturnSuccessWhenChangeStatusToOnline() {
      //arrange
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setStatus(ListingStatus.IN_REVIEW);

      when(listingRepository.findById(anyLong())).thenReturn(Optional.of(listingBean));
      when(listingRepository.save(any(ListingBean.class))).thenReturn(listingBean);

      //act
      ListingBean actualListingBean = listingService.ChangeStatusToOnline(LISTING_ID);

      //assert
      assertThat(actualListingBean).isNotNull();
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      assertThat(listingBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingStatus.ONLINE);
   }

   @Test
   void ShouldReturnSuccessWhenChangeStatusToWaitingApproval() {
      //arrange
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setStatus(ListingStatus.IN_REVIEW);

      when(listingRepository.findById(anyLong())).thenReturn(Optional.of(listingBean));
      when(listingRepository.save(any(ListingBean.class))).thenReturn(listingBean);

      //act
      ListingBean actualListingBean = listingService.submitListing(LISTING_ID, USER_ID);

      //assert
      assertThat(actualListingBean).isNotNull();
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      assertThat(listingBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingStatus.WAITING_APPROVAL);
   }

   @Test
   void ShouldReturnSuccessWhenChangeStatusToDraft() {
      //arrange
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setStatus(ListingStatus.IN_REVIEW);

      when(listingRepository.findById(anyLong())).thenReturn(Optional.of(listingBean));
      when(listingRepository.save(any(ListingBean.class))).thenReturn(listingBean);

      //act
      ListingBean actualListingBean = listingService.cancelSubmissionListing(LISTING_ID, USER_ID);

      //assert
      assertThat(actualListingBean).isNotNull();
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      assertThat(listingBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingStatus.WAITING_APPROVAL);
   }
}