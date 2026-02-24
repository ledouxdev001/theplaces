package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.location.AddListingLocationRequest;
import com.hogo.places.srvc.core.listing.AddListingRequest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingServiceImplTest implements WithAssertions {
   private static final Long USER_ID = 1L;
   private static final String COUNTRY_ID = "cameroon";
   private static final Long CATEGORY_ID  = 1L;
   private static final Long STATE_ID = 1L;
   private static final Long CITY_ID = 1L;
   private static final Long LISTING_ID = 1L;

   @Captor
   private ArgumentCaptor<ListingBean> listingBeanArgumentCaptor;

   @Mock
   private ListingRepository listingRepository;
   @Mock
   private ListingPricingRepository listingPricingRepository;

   private ListingService listingService;

   @BeforeEach
   public void setUp() {
      listingService = new ListingServiceImpl(listingRepository, listingPricingRepository, null);

      when(listingRepository.saveAndFlush(any(ListingBean.class))).thenAnswer(inv -> {
         ListingBean listingBean = inv.getArgument(0);
         listingBean.setId(LISTING_ID);
         return listingBean;
      });
      when(listingRepository.save(any(ListingBean.class))).thenAnswer(inv -> inv.getArgument(0));
   }

   @Test
   public void createListing_shouldSuccess() {
      //Arrange

      //listing
      AddListingRequest addListingRequest = new AddListingRequest();
      addListingRequest.setName("Le titre");
      addListingRequest.setTagline("The tag line");
      addListingRequest.setEmailAddress("luigi@hotmail.com");
      addListingRequest.setPrice(BigDecimal.TEN);
      addListingRequest.setDescription("description");
      addListingRequest.setCategoryId(CATEGORY_ID);
      addListingRequest.setLanguage(Language.EN);
      addListingRequest.setUserId(USER_ID);

      //listing social
      AddListingSocialRequest socialRequestFacebook = new AddListingSocialRequest();
      socialRequestFacebook.setMediaId(ListingSocialType.FACEBOOK.getType());
      socialRequestFacebook.setUrl("https://www.facebook.com");
      AddListingSocialRequest socialRequestTwitter = new AddListingSocialRequest();
      socialRequestTwitter.setMediaId(ListingSocialType.TWITTER.getType());
      socialRequestTwitter.setUrl("https://www.twitter.com");
      AddListingSocialRequest socialRequestYoutube = new AddListingSocialRequest();
      socialRequestYoutube.setMediaId(ListingSocialType.YOUTUBE.getType());
      socialRequestYoutube.setUrl("https://www.youtube.com");

      //listing location
      AddListingLocationRequest listingLocationRequest = new AddListingLocationRequest();
      listingLocationRequest.setCountryId(COUNTRY_ID);
      listingLocationRequest.setStateId(STATE_ID);
      listingLocationRequest.setCityId(CITY_ID);
      listingLocationRequest.setFullAddress("Rue des parages");
      listingLocationRequest.setPhoneNumber("885 939 9903");
      listingLocationRequest.setEmailAddress("luigi@hotmail.com");

      //Act
      ListingBean actualListingBean = listingService.create(addListingRequest, listingLocationRequest,
              List.of(socialRequestFacebook, socialRequestTwitter, socialRequestYoutube));

      //Assert
      assertThat(actualListingBean).isNotNull();
      verify(listingRepository).saveAndFlush(listingBeanArgumentCaptor.capture());
      ListingBean createRepositoryListingBean = listingBeanArgumentCaptor.getValue();
      assertThat(createRepositoryListingBean).isNotNull();

      assertThat(createRepositoryListingBean.getEmailAddress()).isEqualTo("luigi@hotmail.com");
      assertThat(createRepositoryListingBean.getPrice()).isEqualByComparingTo(BigDecimal.TEN);
      assertThat(createRepositoryListingBean.getUserId()).isEqualTo(USER_ID);

      verify(listingRepository).save(listingBeanArgumentCaptor.capture());
      ListingBean saveRepositoryListingBean = listingBeanArgumentCaptor.getAllValues().get(1);
      assertThat(saveRepositoryListingBean.getDescriptions()).isNotNull();
      ListingDescriptionBean listingDescriptionBean = saveRepositoryListingBean.getDescriptions().get(Language.EN);
      assertThat(listingDescriptionBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingDescriptionBean.getName()).isEqualToIgnoringCase("Le titre");
      assertThat(listingDescriptionBean.getDescription()).isEqualToIgnoringCase("description");
      assertThat(listingDescriptionBean.getTagLine()).isEqualToIgnoringCase("The tag line");

      assertThat(saveRepositoryListingBean.getLocations()).isNotEmpty();
      List<ListingLocationBean> locationBeanList = saveRepositoryListingBean.getLocations();
      ListingLocationBean listingLocationBean = locationBeanList.get(0);
      assertThat(listingLocationBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingLocationBean.getCountryId()).isEqualTo(COUNTRY_ID);
      assertThat(listingLocationBean.getStateId()).isEqualTo(STATE_ID);
      assertThat(listingLocationBean.getCityId()).isEqualTo(CITY_ID);
      assertThat(listingLocationBean.getFullAddress()).isEqualTo("Rue des parages");
      assertThat(listingLocationBean.getPhoneNumber()).isEqualTo("885 939 9903");
      assertThat(listingLocationBean.getEmailAddress()).isEqualTo("luigi@hotmail.com");

      assertThat(saveRepositoryListingBean.getSocialMedias()).isNotNull();
      List<ListingSocialBean> socials = saveRepositoryListingBean.getSocialMedias();
      assertThat(socials).isNotNull();
      assertThat(socials).hasSize(3);
      assertThat(socials.get(0).getSocialMediaId()).isEqualTo(ListingSocialType.FACEBOOK.getType());
      assertThat(socials.get(0).getUrl()).isEqualToIgnoringCase("https://www.facebook.com");
      assertThat(socials.get(0).getListingId()).isEqualTo(LISTING_ID);
      assertThat(socials.get(1).getSocialMediaId()).isEqualTo(ListingSocialType.TWITTER.getType());
      assertThat(socials.get(1).getUrl()).isEqualToIgnoringCase("https://www.twitter.com");
      assertThat(socials.get(1).getListingId()).isEqualTo(LISTING_ID);
      assertThat(socials.get(2).getSocialMediaId()).isEqualTo(ListingSocialType.YOUTUBE.getType());
      assertThat(socials.get(2).getUrl()).isEqualToIgnoringCase("https://www.youtube.com");
      assertThat(socials.get(2).getListingId()).isEqualTo(LISTING_ID);

      assertThat(saveRepositoryListingBean.getCategories()).isNotNull();
      List<ListingCategoryBean> categories = saveRepositoryListingBean.getCategories();
      assertThat(categories).isNotNull();
      assertThat(categories).hasSize(1);
      assertThat(categories.get(0).getListingId()).isEqualTo(LISTING_ID);
      assertThat(categories.get(0).getCategoryId()).isEqualTo(CATEGORY_ID);
   }
}
