package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.claim.AddListingClaimRequest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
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
public class ListingClaimServiceImplTest implements WithAssertions {
   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;
   private static final Long CLAIM_ID = 1L;

   @Captor
   private ArgumentCaptor<ListingClaimBean> listingClaimBeanArgumentCaptor;

   @Mock
   private ListingClaimRepository listingClaimRepository;

   private ListingClaimService listingClaimService;

   @BeforeEach
   public void setUp() {
      listingClaimService = new ListingClaimServiceImpl(listingClaimRepository);
   }

   @Test
   public void create_shouldSuccess() {
      //Arrange

      //listing
      AddListingClaimRequest addListingClaimRequest = new AddListingClaimRequest();
      addListingClaimRequest.setUserId(USER_ID);
      addListingClaimRequest.setListingId(LISTING_ID);
      addListingClaimRequest.setMessage("claim message");

      when(listingClaimRepository.saveAndFlush(any(ListingClaimBean.class))).thenAnswer(inv -> {
         ListingClaimBean listingClaimBean = inv.getArgument(0);
         listingClaimBean.setId(CLAIM_ID);
         return listingClaimBean;
      });

      //Act
      ListingClaimBean actualListingClaimBean = listingClaimService.create(addListingClaimRequest);

      //Assert
      assertThat(actualListingClaimBean).isNotNull();
      verify(listingClaimRepository).saveAndFlush(listingClaimBeanArgumentCaptor.capture());
      ListingClaimBean repositoryListingClaimBean = listingClaimBeanArgumentCaptor.getValue();
      assertThat(repositoryListingClaimBean).isNotNull();

      assertThat(repositoryListingClaimBean.getAuthorId()).isEqualTo(USER_ID);
      assertThat(repositoryListingClaimBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(repositoryListingClaimBean.getMessage()).isEqualTo("claim message");
   }

   @Test
   void changeStatusToInReview() {
      //arrange
      ListingClaimBean listingClaimBean = new ListingClaimBean();
      listingClaimBean.setId(CLAIM_ID);
      listingClaimBean.setStatus(ListingClaimStatus.NEW);

      when(listingClaimRepository.findById(anyLong())).thenReturn(Optional.of(listingClaimBean));
      when(listingClaimRepository.save(any(ListingClaimBean.class))).thenReturn(listingClaimBean);

      //act
      ListingClaimBean actualListingClaimBean = listingClaimService.changeStatusToInReview(CLAIM_ID);

      //assert
      assertThat(actualListingClaimBean).isNotNull();
      verify(listingClaimRepository).save(listingClaimBeanArgumentCaptor.capture());
      assertThat(listingClaimBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingClaimStatus.IN_REVIEW);
   }

   @Test
   void changeStatusToClosed() {
      //arrange
      ListingClaimBean listingClaimBean = new ListingClaimBean();
      listingClaimBean.setId(CLAIM_ID);
      listingClaimBean.setStatus(ListingClaimStatus.IN_REVIEW);

      when(listingClaimRepository.findById(anyLong())).thenReturn(Optional.of(listingClaimBean));
      when(listingClaimRepository.save(any(ListingClaimBean.class))).thenReturn(listingClaimBean);

      //act
      ListingClaimBean actualListingClaimBean = listingClaimService.changeStatusToClosed(CLAIM_ID);

      //assert
      assertThat(actualListingClaimBean).isNotNull();
      verify(listingClaimRepository).save(listingClaimBeanArgumentCaptor.capture());
      assertThat(listingClaimBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingClaimStatus.CLOSED);
   }

   @Test
   void changeStatusToReviewed() {
      //arrange
      ListingClaimBean listingClaimBean = new ListingClaimBean();
      listingClaimBean.setId(CLAIM_ID);
      listingClaimBean.setStatus(ListingClaimStatus.NEW);

      when(listingClaimRepository.findById(anyLong())).thenReturn(Optional.of(listingClaimBean));
      when(listingClaimRepository.save(any(ListingClaimBean.class))).thenReturn(listingClaimBean);

      //act
      ListingClaimBean actualListingClaimBean = listingClaimService.changeStatusToReviewed(CLAIM_ID);

      //assert
      assertThat(actualListingClaimBean).isNotNull();
      verify(listingClaimRepository).save(listingClaimBeanArgumentCaptor.capture());
      assertThat(listingClaimBeanArgumentCaptor.getValue().getStatus()).isEqualTo(ListingClaimStatus.REVIEWED);
   }
}
