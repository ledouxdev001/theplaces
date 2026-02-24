package com.hogo.places.srvc.controller.abuse;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Locale;

import static com.hogo.places.srvc.config.JacksonConfig.SIZE;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetListingAbuseControllerTest implements WithAssertions {

   @Mock
   private ListingAbuseService listingAbuseService;

   private GetListingAbuseController getListingAbuseController;


   @BeforeEach
   public void setUp() {
      getListingAbuseController = new GetListingAbuseController(listingAbuseService);
   }

   @Test
   public void testSearch() {
      Language language = Language.EN;
      String country = "cameroon";
      Long cityId = 2L;
      ListingAbuseStatus status = ListingAbuseStatus.NEW;
      Pageable pageable = PageRequest.of(1, SIZE);
      Page<ListingAbuseTo> listingAbuseToPage = new PageImpl<>(List.of(ListingAbuseTo.builder().build()), pageable, 2);
      when(listingAbuseService.search(language, country, cityId, status, pageable))
                     .thenReturn(listingAbuseToPage);

      GetListingAbuseResponse getListingAbuseResponse = getListingAbuseController.search(Locale.ENGLISH, country,
                                       cityId, ListingAbuseStatus.NEW, 1);

      assertThat(getListingAbuseResponse).isNotNull();
      assertThat(getListingAbuseResponse.getTotalItems()).isEqualTo(3);
      List<ListingAbuseTo> abuses = getListingAbuseResponse.getAbuses();
      assertThat(abuses).isNotNull();
      assertThat(abuses).hasSize(1);

   }
}
