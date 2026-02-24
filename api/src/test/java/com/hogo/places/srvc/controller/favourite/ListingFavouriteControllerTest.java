package com.hogo.places.srvc.controller.favourite;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingFavouriteControllerTest implements WithAssertions {
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";


   private ListingFavouriteController listingFavouriteController;

   @Mock
   private SessionComponent sessionComponent;

   @Mock
   private ListingFavouriteService listingFavouriteService;

   @Captor
   private ArgumentCaptor<Long> userIdArgumentCaptor;

   @Captor
   private ArgumentCaptor<Long> listingIdArgumentCaptor;

   @BeforeEach
   public void setUp() {
      listingFavouriteController = new ListingFavouriteController(listingFavouriteService, sessionComponent);

   }

   @Test
   public void createListingFavourite_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      CreateListingFavouriteResponse response = listingFavouriteController.create(LISTING_ID);

      assertThat(response).isNotNull();
      assertThat(response.getListingId()).isNull();
      verify(listingFavouriteService, never()).create(anyLong(), anyLong());
   }

   @Test
   public void createListingFavourite_shouldSuccess() {
      //Arrange
      ListingFavouriteBean listingFavouriteBean = new ListingFavouriteBean();
      listingFavouriteBean.setListingId(LISTING_ID);
      when(listingFavouriteService.create(anyLong(), anyLong()))
              .thenReturn(listingFavouriteBean);
      when(sessionComponent.getUser()).thenReturn(USER_ID);

      //Act
      CreateListingFavouriteResponse response = listingFavouriteController.create(LISTING_ID);

      //Assert
      assertThat(response).isNotNull();
      assertThat(response.getListingId()).isNotNull();
      verify(listingFavouriteService).create(userIdArgumentCaptor.capture(), listingIdArgumentCaptor.capture());
      assertThat(userIdArgumentCaptor.getValue()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(listingIdArgumentCaptor.getValue()).isEqualTo(LISTING_ID);
   }

   @Test
   public void deleteListingFavourite_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      listingFavouriteController.remove(LISTING_ID);

      verify(listingFavouriteService, never()).remove(anyLong(), anyLong());
   }

   @Test
   public void deleteListingFavourite_shouldSuccess() {
      when(sessionComponent.getUser()).thenReturn(USER_ID);

      //Act
      listingFavouriteController.remove(LISTING_ID);
      verify(listingFavouriteService).remove(userIdArgumentCaptor.capture(), listingIdArgumentCaptor.capture());
      assertThat(userIdArgumentCaptor.getValue()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(listingIdArgumentCaptor.getValue()).isEqualTo(LISTING_ID);
   }

}
