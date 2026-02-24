package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.abuse.AddListingAbuseRequest;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingAbuseServiceImplTest implements WithAssertions {
   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;
   private static final Long ABUSE_ID = 1L;

   @Captor
   private ArgumentCaptor<ListingAbuseBean> listingAbuseBeanArgumentCaptor;

   @Mock
   private ListingAbuseRepository listingAbuseRepository;

   private ListingAbuseService listingAbuseService;

   @BeforeEach
   public void setUp() {
      listingAbuseService = new ListingAbuseServiceImpl(listingAbuseRepository);
   }

   @Test
   public void create_shouldSuccess() {
      when(listingAbuseRepository.saveAndFlush(any(ListingAbuseBean.class))).thenAnswer(inv -> {
         ListingAbuseBean listingAbuseBean = inv.getArgument(0);
         listingAbuseBean.setId(ABUSE_ID);
         return listingAbuseBean;
      });
      //Arrange

      //listing
      AddListingAbuseRequest addListingAbuseRequest = new AddListingAbuseRequest();
      addListingAbuseRequest.setUserId(USER_ID);
      addListingAbuseRequest.setListingId(LISTING_ID);
      addListingAbuseRequest.setMessage("abuse message");

      //Act
      ListingAbuseBean actualListingAbuseBean = listingAbuseService.create(addListingAbuseRequest);

      //Assert
      assertThat(actualListingAbuseBean).isNotNull();
      verify(listingAbuseRepository).saveAndFlush(listingAbuseBeanArgumentCaptor.capture());
      ListingAbuseBean repositoryListingAbuseBean = listingAbuseBeanArgumentCaptor.getValue();
      assertThat(repositoryListingAbuseBean).isNotNull();

      assertThat(repositoryListingAbuseBean.getAuthorId()).isEqualTo(USER_ID);
      assertThat(repositoryListingAbuseBean.getListingId()).isEqualTo(LISTING_ID);
      assertThat(repositoryListingAbuseBean.getMessage()).isEqualTo("abuse message");
   }

   @Test
   void shouldReturnSuccessWhenGetAbuse() {
      Language language = Language.EN;
      Long ABUSE_ID = 1L;
      ListingAbuseTo listingAbuse = ListingAbuseTo.builder()
              .id(ABUSE_ID)
              .message("message")
              .build();
      when(listingAbuseRepository.getAbuse(language, ABUSE_ID)).thenReturn(listingAbuse);

      ListingAbuseTo actualListingAbuse = listingAbuseService.getAbuse(language, ABUSE_ID);

      assertThat(actualListingAbuse).isNotNull();
      assertThat(actualListingAbuse.getId()).isEqualTo(ABUSE_ID);
   }
   @Test
   public void shouldReturnSuccessWhenChangeStatusToAccepted(){
      ListingBean listingBean = new ListingBean();
      listingBean.setId(1L);
      listingBean.setEnabled(true);

      ListingAbuseBean listingAbuseBean = new ListingAbuseBean();
      listingAbuseBean.setId(ABUSE_ID);
      listingAbuseBean.setListingId(1L);
      listingAbuseBean.setStatus(ListingAbuseStatus.IN_REVIEW);
      when(listingAbuseRepository.findById(anyLong())).thenReturn(Optional.of(listingAbuseBean));
      when(listingAbuseRepository.save(any(ListingAbuseBean.class))).thenReturn(listingAbuseBean);

      ListingAbuseBean actualListingAbuseBean = listingAbuseService.changeStatusToAccepted(ABUSE_ID);

      assertThat(actualListingAbuseBean).isNotNull();
      verify(listingAbuseRepository).save(listingAbuseBeanArgumentCaptor.capture());
      ListingAbuseBean listingAbuseCaptor = listingAbuseBeanArgumentCaptor.getValue();
      assertThat(listingAbuseCaptor.getStatus()).isEqualTo(ListingAbuseStatus.ACCEPTED);
   }

   @Test
   public void shouldReturnFailedWhenChangeStatusToAccepted() {
      when(listingAbuseRepository.findById(anyLong())).thenReturn(Optional.empty());

      assertThatThrownBy(() -> listingAbuseService.changeStatusToAccepted(ABUSE_ID))
              .isInstanceOf(ResourceNotFound.class);

      verify(listingAbuseRepository).findById(anyLong());
      verify(listingAbuseRepository, never()).save(any(ListingAbuseBean.class));
   }
}
