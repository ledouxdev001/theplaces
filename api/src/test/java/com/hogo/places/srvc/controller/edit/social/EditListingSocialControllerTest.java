package com.hogo.places.srvc.controller.edit.social;

import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.configuration.social.SocialMediaType;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EditListingSocialControllerTest implements WithAssertions {
   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;

   @Mock
   private ListingSocialService listingSocialService;

   @Mock
   private SessionComponent sessionComponent;

   private EditListingSocialController  editListingSocialController;

   @Captor
   private ArgumentCaptor<Long> listingIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<Long> userIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<List<AddListingSocialRequest>> addSocialsArgumentCaptor;

   @BeforeEach
   public void setUp() {
      editListingSocialController = new EditListingSocialController(sessionComponent, listingSocialService);
   }

   @Test
   void editListingSocials() {
      when(sessionComponent.getUser()).thenReturn(USER_ID.toString());
      doNothing().when(listingSocialService).update(anyLong(), anyLong(), anyList());

      //arrange
      ListingSocialRequest listingSocialRequest = new ListingSocialRequest();
      listingSocialRequest.setMediaId(SocialMediaType.FACEBOOK.getType());
      listingSocialRequest.setUrl("https://www.example.com");
      List<ListingSocialRequest> socialRequestList = List.of(listingSocialRequest);

      //act
      EditListingSocialResponse editListingSocialResponse = editListingSocialController.edit(LISTING_ID,
              socialRequestList);

      //assert
      assertThat(editListingSocialResponse.isSuccess()).isTrue();
      verify(listingSocialService).update(listingIdArgumentCaptor.capture(),
              userIdArgumentCaptor.capture(), addSocialsArgumentCaptor.capture());
      assertThat(listingIdArgumentCaptor.getValue()).isEqualTo(LISTING_ID);
      assertThat(userIdArgumentCaptor.getValue()).isEqualTo(USER_ID);
      List<AddListingSocialRequest> actualSocials = addSocialsArgumentCaptor.getValue();
      assertThat(actualSocials).hasSize(1);
      assertThat(actualSocials.get(0).getUrl()).isEqualTo(socialRequestList.get(0).getUrl());
   }
}