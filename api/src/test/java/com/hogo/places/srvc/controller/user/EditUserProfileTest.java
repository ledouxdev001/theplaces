package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.core.user.AddUserLocationRequest;
import com.hogo.places.srvc.core.user.EditProfileRequest;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserLocalizationBean;
import com.hogo.places.srvc.core.user.UserLocalizationService;
import com.hogo.places.srvc.core.user.UserService;
import com.hogo.places.srvc.core.user.images.UserImageService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Locale;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EditUserProfileTest  implements WithAssertions {

   private static final String PHONE_NUMBER = "675959456";
   private static final Locale LOCALE_VALUE = Locale.FRENCH;
   private static final Long USER_ID = 1L;
   private static final String COUNTRY_ID = "canada";
   private static final Long CITY_ID = 1L;
   @Mock
   private UserService userService;
   @Mock
   private UserLocalizationService userLocalizationService;
   @Captor
   private ArgumentCaptor<Long> userIdArgumentCaptor;
   @Captor
   private ArgumentCaptor<EditProfileRequest> editProfileRequestArgumentCaptor;

   @Mock
   private SessionComponent sessionComponent;
   @Mock
   private UserImageService userImageService;
   private UserController userController;

   @BeforeEach
   public void setUp() {
      userController = new UserController(userService, userImageService, sessionComponent, userLocalizationService);
      UserBean userBean = new UserBean();
      userBean.setFirstName("kimbo");
      userBean.setLastName("ledoux");
      userBean.setPhoneNumber(PHONE_NUMBER);
      userBean.setEmailAddress("kimbo@yahoo.com");
      userBean.setHashPassword("1234567");
      userBean.setLanguage(LOCALE_VALUE.getLanguage());
      userBean.setId(USER_ID);

      UserLocalizationBean userLocalizationBean = new UserLocalizationBean();
      userLocalizationBean.setUserId(USER_ID);
      userLocalizationBean.setCityId(CITY_ID);
      userLocalizationBean.setCountryId(COUNTRY_ID);


      when(sessionComponent.getUser()).thenReturn(USER_ID.toString());
      when(userService.updateProfile(anyLong(), any(EditProfileRequest.class))).thenReturn(userBean);
      when(userLocalizationService.saveOrUpdateUserLocation(any(UserBean.class), any(AddUserLocationRequest.class))).thenReturn(userLocalizationBean);
   }

   @Test
   public void editUserProfile() {
      EditProfileRequest editProfileRequest =  new EditProfileRequest();
      editProfileRequest.setPhoneNumber(PHONE_NUMBER);
      editProfileRequest.setCountryId(COUNTRY_ID);
      editProfileRequest.setCityId(CITY_ID);

      GetProfileResponse getProfileResponse = userController.editUserProfile(editProfileRequest);

      assertThat(getProfileResponse.getPhoneNumber()).isEqualTo(PHONE_NUMBER);
      assertThat(getProfileResponse.getCountryId()).isEqualTo(COUNTRY_ID);
      verify(userService).updateProfile(userIdArgumentCaptor.capture(), editProfileRequestArgumentCaptor.capture());
      Long userIdCaptor = userIdArgumentCaptor.getValue();
      assertThat(userIdCaptor).isEqualTo(USER_ID);
      EditProfileRequest editProfileRequestCaptor = editProfileRequestArgumentCaptor.getValue();
      assertThat(editProfileRequestCaptor.getCityId()).isEqualTo(CITY_ID);
      assertThat(editProfileRequestCaptor.getCountryId()).isEqualTo(COUNTRY_ID);
   }
}