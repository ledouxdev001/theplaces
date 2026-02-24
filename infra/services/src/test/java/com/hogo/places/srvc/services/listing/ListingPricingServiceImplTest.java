package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.pricing.TypeOfPricing;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import com.hogo.places.srvc.core.listing.pricing.UpdateListingPricingRequest;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListingPricingServiceImplTest implements WithAssertions {

   @Mock
   private ListingPricingRepository listingPricingRepository;
   @Mock
   private ListingRepository listingRepository;
   @Captor
   private ArgumentCaptor<ListingPricingBean> listingPricingBeanArgumentCaptor;
   private ListingPricingService listingPricingService;
   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;
   private static  final Long LISTING_PRICING_ID = 1L;

   @BeforeEach
   public void setUp(){
      listingPricingService = new ListingPricingServiceImpl(listingRepository, listingPricingRepository);
   }
   @Test
   public void create_shouldSuccess() {
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      ListingPricingBean listingPricingBean = new ListingPricingBean();
      listingPricingBean.setId(LISTING_PRICING_ID);
      listingPricingBean.setListingId(LISTING_ID);
      listingPricingBean.setType(TypeOfPricing.UNIQUE);
      listingPricingBean.setMinPrice(BigDecimal.valueOf(42));

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingPricingRepository.saveAndFlush(any(ListingPricingBean.class))).thenReturn(listingPricingBean);

      //arrange
      UpdateListingPricingRequest updateListingPricingRequest = new UpdateListingPricingRequest();
      updateListingPricingRequest.setType(TypeOfPricing.UNIQUE);
      updateListingPricingRequest.setMinPrice(BigDecimal.valueOf(42));

      //act
      ListingPricingBean actualListingPricing = listingPricingService.create(LISTING_ID, USER_ID, updateListingPricingRequest);

      //assert
      assertThat(actualListingPricing).isNotNull();
      assertThat(actualListingPricing.getId()).isEqualTo(LISTING_PRICING_ID);
      verify(listingPricingRepository).saveAndFlush(listingPricingBeanArgumentCaptor.capture());
      assertThat(listingPricingBeanArgumentCaptor.getValue().getListingId()).isEqualTo(LISTING_ID);
   }

   @Test
   public void save_shouldSuccess(){
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      ListingPricingBean existingListingPricing = new ListingPricingBean();
      existingListingPricing.setId(LISTING_PRICING_ID);
      existingListingPricing.setListingId(LISTING_ID);
      existingListingPricing.setType(TypeOfPricing.RANGE);
      existingListingPricing.setMinPrice(BigDecimal.valueOf(25));
      existingListingPricing.setMaxPrice(BigDecimal.valueOf(40));

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingPricingRepository.findById(anyLong())).thenReturn(Optional.of(existingListingPricing));
      when(listingPricingRepository.save(any(ListingPricingBean.class))).thenReturn(existingListingPricing);

      //arrange
      UpdateListingPricingRequest updateListingPricingRequest = new UpdateListingPricingRequest();
      updateListingPricingRequest.setType(TypeOfPricing.RANGE);
      updateListingPricingRequest.setMinPrice(BigDecimal.valueOf(25));
      updateListingPricingRequest.setMaxPrice(BigDecimal.valueOf(40));

      //act
      ListingPricingBean actualListingPricing = listingPricingService.save(LISTING_ID, USER_ID,
              LISTING_PRICING_ID, updateListingPricingRequest);
      assertThat(actualListingPricing).isNotNull();
      assertThat(actualListingPricing.getId()).isEqualTo(LISTING_PRICING_ID);
      verify(listingPricingRepository).save(listingPricingBeanArgumentCaptor.capture());
      assertThat(listingPricingBeanArgumentCaptor.getValue().getId()).isEqualTo(LISTING_PRICING_ID);
      assertThat(listingPricingBeanArgumentCaptor.getValue().getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingPricingBeanArgumentCaptor.getValue().getMaxPrice()).isEqualTo(BigDecimal.valueOf(40));
   }
}