package com.hogo.places.srvc.controller.edit.description;

import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EditListingDescriptionControllerUT implements WithAssertions {
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";
   private  EditListingDescriptionController editListingDescriptionController;
   @Mock
   private SessionComponent sessionComponent;
   @Mock
   private ListingService listingService;
   @Captor
   private ArgumentCaptor<Long> listingIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> userIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<UpdateListingDescriptionRequest> updateDescriptionRequestArgumentCaptor;


   @BeforeEach
   private void setUp(){
      editListingDescriptionController = new EditListingDescriptionController(listingService, sessionComponent);

      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setEmailAddress("email@address.ca");

      when(sessionComponent.getUser()).thenReturn(USER_ID);
      when(listingService.updateListingDescriptions(anyLong(), anyLong(), any(UpdateListingDescriptionRequest.class)))
              .thenReturn(listingBean);
   }


   @Test
   public void editListingDescription_shouldSuccess(){
      //Arrange

      EditListingDescriptionRequest descriptionBeanFR = new EditListingDescriptionRequest();
      descriptionBeanFR.setDescription("description");
      descriptionBeanFR.setLanguage(Language.FR);
      descriptionBeanFR.setTags("tag1,tag2,tag3");
      descriptionBeanFR.setName("Le titre");
      descriptionBeanFR.setTagLine("La tag line");

      //Act
      EditListingDescriptionResponse actualDescriptionResponse = editListingDescriptionController
              .EditListingDescriptions(LISTING_ID, descriptionBeanFR);

      //Assert
      assertThat(actualDescriptionResponse).isNotNull();
      assertThat(actualDescriptionResponse.getId()).isEqualTo(LISTING_ID);

      verify(listingService).updateListingDescriptions(listingIdArgumentCaptor.capture(), userIdArgumentCaptor.capture(),
              updateDescriptionRequestArgumentCaptor.capture());

      Long actualListingId = listingIdArgumentCaptor.getValue();
      Long actualUserId = userIdArgumentCaptor.getValue();
      UpdateListingDescriptionRequest actualDescriptionRequest = updateDescriptionRequestArgumentCaptor.getValue();

      assertThat(actualListingId).isNotNull();
      assertThat(actualListingId).isEqualTo(LISTING_ID);
      assertThat(actualUserId).isNotNull();
      assertThat(actualUserId).isEqualTo(Long.parseLong(USER_ID));

      assertThat(actualDescriptionRequest).isNotNull();
      assertThat(actualDescriptionRequest.getDescription()).isEqualTo("description");
      assertThat(actualDescriptionRequest.getTags()).isEqualTo("tag1,tag2,tag3");
      assertThat(actualDescriptionRequest.getName()).isEqualTo("Le titre");
      assertThat(actualDescriptionRequest.getTagLine()).isEqualTo("La tag line");
   }
}
