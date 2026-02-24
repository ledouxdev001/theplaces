package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.core.user.UserBean;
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

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChangePasswordTest implements WithAssertions {
   @Mock
   private UserService userService;
   @Mock
   private UserImageService userImageService;
   private UserController userController;
   @Mock
   private SessionComponent sessionComponent;
   @Mock
   private UserLocalizationService userLocalizationService;
   private static  final Long USER_ID = 1L;
   private static final String OLD_PASSWORD = "123456789";
   private static final String NEW_PASSWORD = "123456789";
   @Captor
   private ArgumentCaptor<UserBean> userBeanArgumentCaptor;
   @Captor
   private ArgumentCaptor<String> newPasswordArgumentCaptor;
   @BeforeEach
   public void setUp(){
      userController = new UserController(userService, userImageService, sessionComponent, userLocalizationService);

      UserBean userBean = new UserBean();
      userBean.setId(USER_ID);
      userBean.setFirstName("toto");
      userBean.setLastName("tata");
      userBean.setHashPassword(OLD_PASSWORD);
      userBean.setEmailAddress("toto@yahoo.com");

      when(sessionComponent.getUser()).thenReturn(USER_ID.toString());
      when(userService.findById(anyLong())).thenReturn(Optional.of(userBean));
      when(userService.changePassword(anyString(), any(UserBean.class))).thenReturn(userBean);
   }

   @Test
   public void changePasswordResponse() {
      ChangePasswordRequest changePasswordRequest = new ChangePasswordRequest();
      changePasswordRequest.setNewPassword(NEW_PASSWORD);
      changePasswordRequest.setOldPassword(OLD_PASSWORD);

      ChangePasswordResponse changePasswordResponse = userController.changePasswordResponse(changePasswordRequest);

      assertThat(changePasswordResponse.isSuccess()).isEqualTo(true);
      verify(userService).changePassword(newPasswordArgumentCaptor.capture(), userBeanArgumentCaptor.capture());
      String newPasswordCaptor = newPasswordArgumentCaptor.getValue();
      UserBean userBeanCaptor = userBeanArgumentCaptor.getValue();
      assertThat(newPasswordCaptor).isEqualTo(NEW_PASSWORD);
      assertThat(userBeanCaptor.getHashPassword()).isEqualTo(OLD_PASSWORD);
   }
}