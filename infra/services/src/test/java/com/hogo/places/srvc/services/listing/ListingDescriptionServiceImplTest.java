package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.UpdateListingDescriptionRequest;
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
public class ListingDescriptionServiceImplTest implements WithAssertions {

   private static final Long LISTING_ID = 1L, USER_ID = 1L;
   @Captor
   private ArgumentCaptor<ListingBean> listingBeanArgumentCaptor;
   @Mock
   private ListingRepository listingRepository;
   private ListingService listingService;

   @BeforeEach
   public void setUp() {
      listingService = new ListingServiceImpl(listingRepository, null, null);
      ListingBean editListingBean = new ListingBean();
      editListingBean.setId(LISTING_ID);
      when(listingRepository.save(any(ListingBean.class))).thenAnswer(inv -> inv.getArgument(0));
      when(listingRepository.findByIdAndUserId(anyLong(),anyLong())).thenReturn(Optional.of(editListingBean));
   }

   @Test
   public void editListingDescription_shouldSuccess() {

      //Arrange
      UpdateListingDescriptionRequest descriptionRequestFR = new UpdateListingDescriptionRequest();
      descriptionRequestFR.setName("Le titre");
      descriptionRequestFR.setLanguage(Language.FR);
      descriptionRequestFR.setDescription("La description");
      descriptionRequestFR.setTags("tag1,tag2,tag3");
      descriptionRequestFR.setTagLine("Tagline");

      //Act
      ListingBean actualEditDescriptionListingBean = listingService.updateListingDescriptions(LISTING_ID,
              USER_ID, descriptionRequestFR);

      //Assert
      assertThat(actualEditDescriptionListingBean).isNotNull();
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      ListingBean repositoryEditDescriptionListingBean = listingBeanArgumentCaptor.getValue();
      assertThat(repositoryEditDescriptionListingBean).isNotNull();
      assertThat(repositoryEditDescriptionListingBean.getDescriptions()).isNotNull();
      ListingDescriptionBean listingDescriptionBeanFR = repositoryEditDescriptionListingBean.getDescriptions().get(Language.FR);
      assertThat(listingDescriptionBeanFR.getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingDescriptionBeanFR.getName()).isEqualToIgnoringCase("Le titre");
      assertThat(listingDescriptionBeanFR.getDescription()).isEqualToIgnoringCase("La description");
      assertThat(listingDescriptionBeanFR.getTagLine()).isEqualToIgnoringCase("Tagline");
   }
}
