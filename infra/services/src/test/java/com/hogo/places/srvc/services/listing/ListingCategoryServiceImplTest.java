package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryRepository;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListingCategoryServiceImplTest implements WithAssertions {
   private ListingCategoryService listingCategoryService;
   @Mock
   private ListingCategoryRepository listingCategoryRepository;
   @Mock
   private ListingRepository listingRepository;
   @Captor
   private ArgumentCaptor<ListingCategoryBean> listingCategoryBeanArgumentCaptor;
   private static final Long LISTING_ID = 1L;
   private static final Long USER_ID = 1L;
   private static final Long CATEGORY_ID = 1L;

   @BeforeEach
   public void setUp() {
      listingCategoryService = new ListingCategoryServiceImpl(listingCategoryRepository, listingRepository);
   }

   @Test
   void updateListingCategories() {
      ListingCategoryBean listingCategoryBean = new ListingCategoryBean();
      listingCategoryBean.setListingId(LISTING_ID);
      listingCategoryBean.setCategoryId(CATEGORY_ID);
      listingCategoryBean.setDefaultCategory(false);

      ListingBean listingBean =  new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingCategoryRepository.findByListingIdAndCategoryId(anyLong(), anyLong())).thenReturn(Optional.empty());
      when(listingCategoryRepository.save(any(ListingCategoryBean.class))).thenReturn(listingCategoryBean);

      listingCategoryService.save(LISTING_ID, USER_ID, Set.of(CATEGORY_ID));

      verify(listingCategoryRepository).save(listingCategoryBeanArgumentCaptor.capture());
      assertThat(listingCategoryBeanArgumentCaptor.getValue().getCategoryId()).isEqualTo(CATEGORY_ID);
      assertThat(listingCategoryBeanArgumentCaptor.getValue().getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingCategoryBeanArgumentCaptor.getValue().isDefaultCategory()).isFalse();
   }

   @Test
   void deleteListingCategory() {
      ListingCategoryBean listingCategoryBean = new ListingCategoryBean();
      listingCategoryBean.setListingId(LISTING_ID);
      listingCategoryBean.setCategoryId(CATEGORY_ID);
      listingCategoryBean.setDefaultCategory(false);

      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingCategoryRepository.findByListingIdAndCategoryId(anyLong(), anyLong())).thenReturn(Optional.of(listingCategoryBean));
      doNothing().when(listingCategoryRepository).deleteByListingIdAndCategoryId(anyLong(), anyLong());

      listingCategoryService.delete(LISTING_ID, USER_ID, CATEGORY_ID);

      verify(listingCategoryRepository).findByListingIdAndCategoryId(anyLong(), anyLong());
      verify(listingCategoryRepository).deleteByListingIdAndCategoryId(anyLong(), anyLong());
   }

   @Test
   void setAsDefault() {
      ListingCategoryBean listingCategoryBean = new ListingCategoryBean();
      listingCategoryBean.setListingId(LISTING_ID);
      listingCategoryBean.setCategoryId(2L);
      listingCategoryBean.setDefaultCategory(true);

      ListingCategoryBean existingListingCategory = new ListingCategoryBean();
      existingListingCategory.setListingId(LISTING_ID);
      existingListingCategory.setCategoryId(CATEGORY_ID);
      existingListingCategory.setDefaultCategory(true);

      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingCategoryRepository.getDefaultCategory(anyLong())).thenReturn(Optional.of(existingListingCategory));
      when(listingCategoryRepository.save(any(ListingCategoryBean.class))).thenAnswer( inv -> {
         ListingCategoryBean listingCategory = inv.getArgument(0);
         if(listingCategory.getCategoryId() == CATEGORY_ID) {
            return existingListingCategory;
         }
         if(listingCategory.getCategoryId() == 2L) {
            return  listingCategoryBean;
         }
         return null;
      });
      when(listingCategoryRepository.findByListingIdAndCategoryId(anyLong(), anyLong())).thenReturn(Optional.of(listingCategoryBean));

      ListingCategoryBean actualListingCategory = listingCategoryService.setAsDefault(LISTING_ID, USER_ID, CATEGORY_ID);

      assertThat(actualListingCategory).isNotNull();
      assertThat(actualListingCategory.isDefaultCategory()).isTrue();
      verify(listingCategoryRepository, times(2)).save(listingCategoryBeanArgumentCaptor.capture());
      assertThat(listingCategoryBeanArgumentCaptor.getValue().getCategoryId()).isEqualTo(2L);
      assertThat(listingCategoryBeanArgumentCaptor.getValue().getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingCategoryBeanArgumentCaptor.getValue().isDefaultCategory()).isTrue();
   }
}