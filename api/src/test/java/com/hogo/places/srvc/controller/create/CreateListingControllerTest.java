package com.hogo.places.srvc.controller.create;

import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.location.AddListingLocationRequest;
import com.hogo.places.srvc.core.listing.AddListingRequest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialType;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreateListingControllerTest implements WithAssertions {
   private static final Locale LOCALE_LANGUAGE = Locale.ENGLISH;
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";
   private static final String COUNTRY_ID = "cameroon";
   private static final Long CATEGORY_ID  = 1L;
   private static final Long STATE_ID = 1L;
   private static final Long CITY_ID = 1L;

   private CreateListingController createListingController;
   @Mock
   private SessionComponent sessionComponent;

   @Mock
   private ListingService listingService;

   @Captor
   private ArgumentCaptor<AddListingRequest> addListingRequestArgumentCaptor;

   @Captor
   private ArgumentCaptor<List<AddListingSocialRequest>> addListingSocialRequestArgumentCaptor;

   @Captor
   private ArgumentCaptor<AddListingLocationRequest> addListingLocationRequestArgumentCaptor;

   @BeforeEach
   public void setUp() {
      createListingController = new CreateListingController(listingService, sessionComponent);

   }

   @Test
   public void createListing_shouldNullId() {
      when(sessionComponent.getUser()).thenReturn(null);

      //Act
      CreateListingResponse actualListingResponse = createListingController.create(new CreateListingRequest(), LOCALE_LANGUAGE);

      assertThat(actualListingResponse).isNotNull();
      assertThat(actualListingResponse.getId()).isNull();
   }

   @Test
   public void createListing_shouldSuccess() {
      //Arrange
      //listing bean
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);

      when(sessionComponent.getUser()).thenReturn(USER_ID);

      when(listingService.create(any(AddListingRequest.class), any(AddListingLocationRequest.class), anyList()))
              .thenReturn(listingBean);

      //listing
      CreateListingRequest createListingRequest = new CreateListingRequest();
      createListingRequest.setName("Le titre");
      createListingRequest.setTagLine("The tag line");
      createListingRequest.setPrice(BigDecimal.TEN);
      createListingRequest.setEmailAddress("luigi@hotmail.com");
      createListingRequest.setDescription("description");
      createListingRequest.setCategoryId(CATEGORY_ID);

      //listing social
      ListingSocialRequest listingSocialRequest = new ListingSocialRequest();
      listingSocialRequest.setMediaId(ListingSocialType.FACEBOOK.getType());
      listingSocialRequest.setUrl("https://www.facebookl.com");
      ListingSocialRequest socialRequestTwitter = new ListingSocialRequest();
      socialRequestTwitter.setMediaId(ListingSocialType.TWITTER.getType());
      socialRequestTwitter.setUrl("https://www.twitter.com");
      ListingSocialRequest socialRequestYoutube = new ListingSocialRequest();
      socialRequestYoutube.setMediaId(ListingSocialType.YOUTUBE.getType());
      socialRequestYoutube.setUrl("https://www.youtube.com");

      createListingRequest.setSocials(List.of(listingSocialRequest, socialRequestTwitter, socialRequestYoutube));

      //listing location
      com.hogo.places.srvc.controller.create.location.ListingLocationRequest listingLocationRequest = new com.hogo.places.srvc.controller.create.location.ListingLocationRequest();
      listingLocationRequest.setCountryId(COUNTRY_ID);
      listingLocationRequest.setStateId(STATE_ID);
      listingLocationRequest.setCityId(CITY_ID);
      listingLocationRequest.setFullAddress("Rue des parages");
      listingLocationRequest.setPhoneNumber("885 939 9903");
      createListingRequest.setLocation(listingLocationRequest);

      //Act
      CreateListingResponse actualListingResponse = createListingController.create(createListingRequest, LOCALE_LANGUAGE);

      //Assert
      assertThat(actualListingResponse).isNotNull();
      assertThat(actualListingResponse.getId()).isEqualTo(LISTING_ID);
      verify(listingService).create(addListingRequestArgumentCaptor.capture(),
              addListingLocationRequestArgumentCaptor.capture(), addListingSocialRequestArgumentCaptor.capture());

      AddListingRequest actualListingRequest = addListingRequestArgumentCaptor.getValue();
      assertThat(actualListingRequest).isNotNull();
      assertThat(actualListingRequest.getName()).isEqualToIgnoringCase("Le titre");
      assertThat(actualListingRequest.getTagline()).isEqualToIgnoringCase("The tag line");
      assertThat(actualListingRequest.getEmailAddress()).isEqualToIgnoringCase("luigi@hotmail.com");
      assertThat(actualListingRequest.getPrice()).isEqualByComparingTo(BigDecimal.TEN);
      assertThat(actualListingRequest.getDescription()).isEqualToIgnoringCase("description");
      assertThat(actualListingRequest.getCategoryId()).isEqualTo(CATEGORY_ID);

      AddListingLocationRequest addListingLocationRequest = addListingLocationRequestArgumentCaptor.getValue();
      assertThat(addListingLocationRequest.getCountryId()).isEqualTo(COUNTRY_ID);
      assertThat(addListingLocationRequest.getStateId()).isEqualTo(STATE_ID);
      assertThat(addListingLocationRequest.getCityId()).isEqualTo(CITY_ID);
      assertThat(addListingLocationRequest.getFullAddress()).isEqualTo("Rue des parages");
      assertThat(addListingLocationRequest.getPhoneNumber()).isEqualTo("885 939 9903");


      List<AddListingSocialRequest> socials = addListingSocialRequestArgumentCaptor.getValue();
      assertThat(socials).isNotNull();
      assertThat(socials).hasSize(3);
      assertThat(socials.get(0).getMediaId()).isEqualTo(ListingSocialType.FACEBOOK.getType());
      assertThat(socials.get(0).getUrl()).isEqualTo("https://www.facebookl.com");
      assertThat(socials.get(1).getMediaId()).isEqualTo(ListingSocialType.TWITTER.getType());
      assertThat(socials.get(1).getUrl()).isEqualTo("https://www.twitter.com");
      assertThat(socials.get(2).getMediaId()).isEqualTo(ListingSocialType.YOUTUBE.getType());
      assertThat(socials.get(2).getUrl()).isEqualToIgnoringCase("https://www.youtube.com");
   }

}
