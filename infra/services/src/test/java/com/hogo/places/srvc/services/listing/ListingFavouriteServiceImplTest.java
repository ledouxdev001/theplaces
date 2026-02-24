package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteRepository;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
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
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingFavouriteServiceImplTest implements WithAssertions {
   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;

   @Captor
   private ArgumentCaptor<ListingFavouriteBean> listingFavouriteBeanArgumentCaptor;

   @Mock
   private ListingFavouriteRepository listingFavouriteRepository;
   @Mock
   private ListingBadgeRepository listingBadgeRepository;

   private ListingFavouriteService listingFavouriteService;

   @BeforeEach
   public void setUp() {
      listingFavouriteService = new ListingFavouriteServiceImpl(listingFavouriteRepository, listingBadgeRepository);
   }

   @Test
   public void create_shouldSuccess() {
      when(listingFavouriteRepository.saveAndFlush(any(ListingFavouriteBean.class)))
              .thenAnswer(inv -> inv.getArgument(0));

      //Act
      ListingFavouriteBean listingFavouriteBean = listingFavouriteService.create(USER_ID, LISTING_ID);

      //Assert
      assertThat(listingFavouriteBean).isNotNull();
      verify(listingFavouriteRepository).saveAndFlush(listingFavouriteBeanArgumentCaptor.capture());
      ListingFavouriteBean repositoryListingFavouriteBean = listingFavouriteBeanArgumentCaptor.getValue();
      assertThat(repositoryListingFavouriteBean).isNotNull();
      assertThat(repositoryListingFavouriteBean.getUserId()).isEqualTo(USER_ID);
      assertThat(repositoryListingFavouriteBean.getListingId()).isEqualTo(LISTING_ID);
   }

   @Test
   public void create_noSave() {
      when(listingFavouriteRepository.findByListingIdAndUserId(anyLong(), anyLong()))
              .thenReturn(Optional.of(ListingFavouriteBean.builder()
                                                .build()));

      //Act
      ListingFavouriteBean listingFavouriteBean = listingFavouriteService.create(USER_ID, LISTING_ID);

      //Assert
      assertThat(listingFavouriteBean).isNotNull();
      verify(listingFavouriteRepository, never()).saveAndFlush(any(ListingFavouriteBean.class));
      verify(listingFavouriteRepository).findByListingIdAndUserId(anyLong(), anyLong());
   }

   @Test
   public void remove_success() {
      when(listingFavouriteRepository.findByListingIdAndUserId(anyLong(), anyLong()))
              .thenReturn(Optional.of(ListingFavouriteBean.builder()
                      .userId(USER_ID)
                      .listingId(LISTING_ID)
                      .build()));
      doNothing().when(listingFavouriteRepository).delete(any(ListingFavouriteBean.class));

      //Act
      listingFavouriteService.remove(USER_ID, LISTING_ID);

      //Assert
      verify(listingFavouriteRepository).findByListingIdAndUserId(anyLong(), anyLong());
      verify(listingFavouriteRepository).delete(listingFavouriteBeanArgumentCaptor.capture());
      ListingFavouriteBean repositoryListingFavouriteBean = listingFavouriteBeanArgumentCaptor.getValue();
      assertThat(repositoryListingFavouriteBean).isNotNull();
      assertThat(repositoryListingFavouriteBean.getUserId()).isEqualTo(USER_ID);
      assertThat(repositoryListingFavouriteBean.getListingId()).isEqualTo(LISTING_ID);
   }

   @Test
   public void remove_failed() {
      when(listingFavouriteRepository.findByListingIdAndUserId(anyLong(), anyLong()))
              .thenReturn(Optional.empty());

      //Act
      assertThatThrownBy(() -> listingFavouriteService.remove(USER_ID, LISTING_ID))
              .isInstanceOf(ResourceNotFound.class);

      //Assert
      verify(listingFavouriteRepository).findByListingIdAndUserId(anyLong(), anyLong());
      verify(listingFavouriteRepository, never()).delete(any(ListingFavouriteBean.class));
   }

}
