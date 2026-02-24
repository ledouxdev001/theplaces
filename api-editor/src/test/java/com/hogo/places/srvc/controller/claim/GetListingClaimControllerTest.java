package com.hogo.places.srvc.controller.claim;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.claim.ListingClaimTo;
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
public class GetListingClaimControllerTest implements WithAssertions {

   @Mock
   private ListingClaimService listingClaimService;

   private GetListingClaimController getListingClaimController;


   @BeforeEach
   public void setUp() {
      getListingClaimController = new GetListingClaimController(listingClaimService);
   }

   @Test
   public void testSearch() {
      Language language = Language.EN;
      String country = "cameroon";
      Long cityId = 2L;
      ListingClaimStatus status = ListingClaimStatus.NEW;
      Pageable pageable = PageRequest.of(1, SIZE);
      Page<ListingClaimTo> listingClaimToPage = new PageImpl<>(List.of(ListingClaimTo.builder().build()), pageable, 2);
      when(listingClaimService.search(language, country, cityId, status, pageable))
                     .thenReturn(listingClaimToPage);

      GetListingClaimResponse getListingClaimResponse = getListingClaimController.search(Locale.ENGLISH, country,
                                       cityId, ListingClaimStatus.NEW, 1);

      assertThat(getListingClaimResponse).isNotNull();
      assertThat(getListingClaimResponse.getTotalItems()).isEqualTo(3);
      List<ListingClaimTo> claims = getListingClaimResponse.getClaims();
      assertThat(claims).isNotNull();
      assertThat(claims).hasSize(1);

   }
}
