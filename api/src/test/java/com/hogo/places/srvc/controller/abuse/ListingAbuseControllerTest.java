package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.abuse.AddListingAbuseRequest;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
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
public class ListingAbuseControllerTest implements WithAssertions {
   private static final Long LISTING_ID = 1L;
   private static final Long ABUSE_ID = 1L;
   private static final String USER_ID = "1";


   private ListingAbuseController listingAbuseController;

   @Mock
   private SessionComponent sessionComponent;

   @Mock
   private ListingAbuseService listingAbuseService;

   @Captor
   private ArgumentCaptor<AddListingAbuseRequest> addListingAbuseRequestArgumentCaptor;

   @BeforeEach
   public void setUp() {
      listingAbuseController = new ListingAbuseController(listingAbuseService, sessionComponent);

   }

   @Test
   public void createListingClaim_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      CreateListingAbuseResponse listingAbuseResponse = listingAbuseController.create(new CreateListingAbuseRequest(),
                                                            LISTING_ID);

      assertThat(listingAbuseResponse).isNotNull();
      assertThat(listingAbuseResponse.getId()).isNull();
      verify(listingAbuseService, never()).create(any(AddListingAbuseRequest.class));
   }

   @Test
   public void createListingClaim_shouldSuccess() {
      //Arrange
      //listing claim bean
      ListingAbuseBean listingAbuseBean = new ListingAbuseBean();
      listingAbuseBean.setId(ABUSE_ID);
      when(listingAbuseService.create(any(AddListingAbuseRequest.class)))
              .thenReturn(listingAbuseBean);
      when(sessionComponent.getUser()).thenReturn(USER_ID);

      CreateListingAbuseRequest createListingAbuseRequest = new CreateListingAbuseRequest();
      createListingAbuseRequest.setMessage("abuse message");

      //Act
      CreateListingAbuseResponse listingAbuseResponse = listingAbuseController.create(createListingAbuseRequest,
                                                            LISTING_ID);

      //Assert
      assertThat(listingAbuseResponse).isNotNull();
      assertThat(listingAbuseResponse.getId()).isEqualTo(ABUSE_ID);
      verify(listingAbuseService).create(addListingAbuseRequestArgumentCaptor.capture());
      AddListingAbuseRequest actualListingAbuseRequest = addListingAbuseRequestArgumentCaptor.getValue();

      assertThat(actualListingAbuseRequest).isNotNull();
      assertThat(actualListingAbuseRequest.getListingId()).isEqualTo(LISTING_ID);
      assertThat(actualListingAbuseRequest.getUserId()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(actualListingAbuseRequest.getMessage()).isEqualTo("abuse message");
   }

}
