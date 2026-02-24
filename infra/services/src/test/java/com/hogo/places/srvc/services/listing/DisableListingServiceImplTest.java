package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DisableListingServiceImplTest implements WithAssertions {

   @Mock
   private ListingRepository listingRepository;
   private ListingService listingService;
   private static final Long LISTING_ID = 1L;

   @BeforeEach
   void setUp(){
      listingService = new ListingServiceImpl(listingRepository, null, null);
   }

   @Test
   void shouldReturnSuccessWhenDisableListing(){
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setEnabled(true);
      when(listingRepository.findById(anyLong())).thenReturn(Optional.of(listingBean));
      when(listingRepository.save(any(ListingBean.class))).thenReturn(listingBean);

      ListingBean actualListingBean = listingService.disable(LISTING_ID);

      assertThat(actualListingBean).isNotNull();
      ArgumentCaptor<ListingBean> listingBeanArgumentCaptor = ArgumentCaptor.forClass(ListingBean.class);
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      assertThat(listingBeanArgumentCaptor.getValue().isEnabled()).isFalse();
   }

   @Test
   void shouldReturnFailedWhenDisableListing(){
      when(listingRepository.findById(anyLong())).thenReturn(Optional.empty());

      assertThatThrownBy(() -> listingService.disable(LISTING_ID))
              .isInstanceOf(ResourceNotFound.class);

      verify(listingRepository).findById(anyLong());
      verify(listingRepository, never()).save(any(ListingBean.class));
   }
}
