package com.hogo.places.srvc.controller.edit.location;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationService;
import com.hogo.places.srvc.core.listing.location.UpdateListingLocationRequest;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EditListingLocationControllerTest implements WithAssertions {
   private EditListingLocationController editListingLocationController;
   @Mock
   private SessionComponent sessionComponent;

   @Mock
   private ListingService listingService;
   @Mock
   private ListingLocationService listingLocationService;
   @Captor
   private ArgumentCaptor<EditListingLocationRequest> editListingLocationArgumentCaptor;
   @Captor
   private ArgumentCaptor<UpdateListingLocationRequest> updateListingLocationArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> listingIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> locationIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> userIdArgumentCaptor;
   private static final Long LOCATION_ID = 1L;

   public static final Long LISTING_ID=1L;
   private static final Long USER_ID = 1L;

   @BeforeEach
   public void setUp() {
      editListingLocationController = new EditListingLocationController(listingService, sessionComponent,
                                                                           listingLocationService);
   }

   @Test
   void editListingLocation_shouldSuccess() {
      //listing
      //arrange
      ListingLocationBean existingListingLocationBean = new ListingLocationBean();
      existingListingLocationBean.setId(LOCATION_ID);
      existingListingLocationBean.setCountryId("canada");
      existingListingLocationBean.setStateId(2L);
      existingListingLocationBean.setCityId(2L);
      existingListingLocationBean.setListingId(3L);
      existingListingLocationBean.setEmailAddress("toto@yahoo.com");
      existingListingLocationBean.setFullAddress("Rue ndogpassi ");
      existingListingLocationBean.setPhoneNumber("0043434343");
      existingListingLocationBean.setWebsite("www.example.com");
      existingListingLocationBean.setHidden(false);
      existingListingLocationBean.setDefaultLocation(true);

      when(sessionComponent.getUser()).thenReturn(USER_ID.toString());
      when(listingLocationService.save(anyLong(), anyLong(), anyLong(), any(UpdateListingLocationRequest.class)))
                                             .thenReturn(existingListingLocationBean);

      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setCountry("canada");
      editListingLocationRequest.setState(2L);
      editListingLocationRequest.setCity(3L);
      editListingLocationRequest.setFullAddress("Rue ndogpassi");
      editListingLocationRequest.setPhoneNumber("0043434343");
      editListingLocationRequest.setWebsite("www.example.com");
      editListingLocationRequest.setHidden(false);

      //act
      EditListingLocationResponse editListingLocationResponse = editListingLocationController.edit(LISTING_ID,
                                                LOCATION_ID, editListingLocationRequest);

      //assert
      assertThat(editListingLocationResponse.getId()).isEqualTo(LOCATION_ID);
      verify(listingLocationService).save(listingIdArgumentCaptor.capture(), userIdArgumentCaptor.capture(),
              locationIdArgumentCaptor.capture(), updateListingLocationArgumentCaptor.capture());
      UpdateListingLocationRequest updateListingLocations = updateListingLocationArgumentCaptor.getValue();
      assertThat(updateListingLocations.getEmailAddress()).isEqualTo(editListingLocationRequest.getEmailAddress());
      Long listingIdCaptor = listingIdArgumentCaptor.getValue();
      assertThat(listingIdCaptor).isEqualTo(LISTING_ID);
      Long locationIdCaptor = locationIdArgumentCaptor.getValue();
      assertThat(locationIdCaptor).isEqualTo(LOCATION_ID);
   }

   @Test
   public void deleteListingLocation_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      editListingLocationController.delete(LISTING_ID, LOCATION_ID);

      verify(listingLocationService, never()).delete(anyLong(), anyLong(), anyLong());
   }

   @Test
   public void deleteListingLocation_shouldSuccess() {
      ListingLocationBean existingListingLocationBean = new ListingLocationBean();
      existingListingLocationBean.setId(LOCATION_ID);
      existingListingLocationBean.setCountryId("canada");
      existingListingLocationBean.setStateId(2L);
      existingListingLocationBean.setCityId(2L);
      existingListingLocationBean.setListingId(3L);
      existingListingLocationBean.setEmailAddress("toto@yahoo.com");
      existingListingLocationBean.setFullAddress("Rue ndogpassi ");
      existingListingLocationBean.setPhoneNumber("4343-4343");
      existingListingLocationBean.setWebsite("www.example.com");
      existingListingLocationBean.setHidden(false);
      existingListingLocationBean.setDefaultLocation(true);

      when(sessionComponent.getUser()).thenReturn(String.valueOf(USER_ID));
      doNothing().when(listingLocationService).delete(anyLong(), anyLong(), anyLong());

      //Act
      editListingLocationController.delete(LISTING_ID, LOCATION_ID);

      verify(listingLocationService).delete(listingIdArgumentCaptor.capture(), locationIdArgumentCaptor.capture(),
              userIdArgumentCaptor.capture());
      assertThat(locationIdArgumentCaptor.getValue()).isEqualTo(LOCATION_ID);
   }

   @Test
   public void changeDefaultLocation_shouldNull() {
      when(sessionComponent.getUser()).thenReturn(null);

      //arrange
      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setId(LOCATION_ID);

      //Act
      editListingLocationController.setAsDefault(LISTING_ID, LOCATION_ID);

      verify(listingLocationService, never()).setAsDefault(anyLong(), anyLong(), anyLong());
   }

   @Test
   public void changeDefaultLocation_shouldSuccess() {
      //arrange
      ListingLocationBean listingLocationBean = new ListingLocationBean();
      listingLocationBean.setId(LOCATION_ID);
      listingLocationBean.setListingId(LISTING_ID);
      listingLocationBean.setDefaultLocation(true);
      when(listingLocationService.setAsDefault(anyLong(), anyLong(), anyLong())).thenReturn(listingLocationBean);
      EditListingLocationRequest editListingLocationRequest = new EditListingLocationRequest();
      editListingLocationRequest.setId(LOCATION_ID);
      when(sessionComponent.getUser()).thenReturn(USER_ID.toString());

      //act
      EditListingLocationResponse editListingLocationResponse = editListingLocationController.setAsDefault(LISTING_ID,
              LOCATION_ID);

      verify(listingLocationService).setAsDefault(locationIdArgumentCaptor.capture(), listingIdArgumentCaptor.capture(), userIdArgumentCaptor.capture());
      assertThat(locationIdArgumentCaptor.getValue()).isEqualTo(LOCATION_ID);
      assertThat(listingIdArgumentCaptor.getValue()).isEqualTo(LISTING_ID);
   }

}