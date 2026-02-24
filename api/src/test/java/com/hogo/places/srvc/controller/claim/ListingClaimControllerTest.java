package com.hogo.places.srvc.controller.claim;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.claim.AddListingClaimRequest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingClaimControllerTest implements WithAssertions {
   private static final Long LISTING_ID = 1L;
   private static final Long CLAIM_ID = 1L;
   private static final String USER_ID = "1";


   private ListingClaimController listingClaimController;

   @Mock
   private SessionComponent sessionComponent;

   @Mock
   private ListingClaimService listingClaimService;

   @Captor
   private ArgumentCaptor<AddListingClaimRequest> addListingClaimRequestArgumentCaptor;

   @BeforeEach
   public void setUp() {
      listingClaimController = new ListingClaimController(listingClaimService, sessionComponent);

   }

   @Test
   public void createListingClaim_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      CreateListingClaimResponse listingClaimResponse = listingClaimController.create(new CreateListingClaimRequest(),
                                                            LISTING_ID);

      assertThat(listingClaimResponse).isNotNull();
      assertThat(listingClaimResponse.getId()).isNull();
      verify(listingClaimService, never()).create(any(AddListingClaimRequest.class));
   }

   @Test
   public void createListingClaim_shouldSuccess() {
      //Arrange
      //listing claim bean
      ListingClaimBean listingClaimBean = new ListingClaimBean();
      listingClaimBean.setId(CLAIM_ID);
      when(listingClaimService.create(any(AddListingClaimRequest.class)))
              .thenReturn(listingClaimBean);
      when(sessionComponent.getUser()).thenReturn(USER_ID);

      CreateListingClaimRequest createListingClaimRequest = new CreateListingClaimRequest();
      createListingClaimRequest.setMessage("claim message");

      //Act
      CreateListingClaimResponse listingClaimResponse = listingClaimController.create(createListingClaimRequest,
                                                            LISTING_ID);

      //Assert
      assertThat(listingClaimResponse).isNotNull();
      assertThat(listingClaimResponse.getId()).isEqualTo(CLAIM_ID);
      verify(listingClaimService).create(addListingClaimRequestArgumentCaptor.capture());
      AddListingClaimRequest actualListingClaimRequest = addListingClaimRequestArgumentCaptor.getValue();

      assertThat(actualListingClaimRequest).isNotNull();
      assertThat(actualListingClaimRequest.getListingId()).isEqualTo(LISTING_ID);
      assertThat(actualListingClaimRequest.getUserId()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(actualListingClaimRequest.getMessage()).isEqualTo("claim message");
   }

}
