package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureBean;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingFeatureServiceImplTest implements WithAssertions {
   private ListingFeatureServiceImpl listingFeatureService;
   @Mock
   private ListingFeatureRepository listingFeatureRepository;
   @Mock
   private ListingRepository listingRepository;
   private static final Long LISTING_ID = 1L;
   private static final String FEATURE_ID = "testFeature";
   private static final Long USER_ID = 1L;
   @Captor
   private ArgumentCaptor<ListingBean> listingBeanArgumentCaptor;

   @BeforeEach
   public void setUp() {
      listingFeatureService = new ListingFeatureServiceImpl(listingFeatureRepository, listingRepository);
   }

   @Test
   public void testUpdateListingFeature() {
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);
      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));

      ListingFeatureBean oldListingFeatureBean = new ListingFeatureBean();
      oldListingFeatureBean.setFeatureId(FEATURE_ID + "1");
      oldListingFeatureBean.setListingId(LISTING_ID);
      ListingFeatureBean secondOldListingFeatureBean = new ListingFeatureBean();
      secondOldListingFeatureBean.setFeatureId(FEATURE_ID + "2");
      secondOldListingFeatureBean.setListingId(LISTING_ID);
      listingBean.setFeatures(List.of(oldListingFeatureBean, secondOldListingFeatureBean));

      doNothing().when(listingFeatureRepository).deleteAllInBatch(anyCollection());
      when(listingRepository.save(any(ListingBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      listingFeatureService.update(LISTING_ID, USER_ID, List.of(FEATURE_ID));

      verify(listingRepository).findByIdAndUserId(anyLong(), anyLong());
      verify(listingFeatureRepository).deleteAllInBatch(anyCollection());
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      ListingBean listingBeanCaptor = listingBeanArgumentCaptor.getValue();
      assertThat(listingBeanCaptor).isNotNull();
      List<ListingFeatureBean> actualFeatures = listingBeanCaptor.getFeatures();
      assertThat(actualFeatures.get(0).getFeatureId()).isEqualTo(FEATURE_ID);
      assertThat(actualFeatures.get(0).getListingId()).isEqualTo(LISTING_ID);
   }
}