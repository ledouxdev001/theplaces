package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.picture.UserProfilePicture;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.user.AddUserLocationRequest;
import com.hogo.places.srvc.core.user.AddUserValidatedRequest;
import com.hogo.places.srvc.core.user.EditProfileRequest;
import com.hogo.places.srvc.core.user.LoginValidatedRequest;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserLocalizationBean;
import com.hogo.places.srvc.core.user.UserLocalizationService;
import com.hogo.places.srvc.core.user.UserService;
import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.Optional;

@RestController
@RequestMapping(path = "/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController extends AbstractController {

   private UserService userService;
   private UserImageService userImageService;
   private SessionComponent sessionComponent;
   private UserLocalizationService userLocalizationService;

   public UserController(UserService userService, UserImageService userImageService,
                         SessionComponent sessionComponent, UserLocalizationService userLocalizationService) {
      this.userService = userService;
      this.userImageService = userImageService;
      this.sessionComponent = sessionComponent;
      this.userLocalizationService = userLocalizationService;
   }

   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public CreateUserResponse create(@Validated @RequestBody AddUserRequest addUserRequest, Locale locale) {
      Language language = getLanguage(locale);
      CreateUserResponse createUserResponse = new CreateUserResponse();
      createUserResponse.setDataRecaptchaExist(false);

      if (!addUserRequest.getReCaptcha().isEmpty()) {
         AddUserValidatedRequest addUserValidatedRequest = setToAddUserValidatedRequest(addUserRequest);
         userService.create(addUserValidatedRequest, language);

         createUserResponse.setSuccess(true);
         createUserResponse.setDataRecaptchaExist(true);
      }
      return createUserResponse;
   }

   @PostMapping(path = "/login")
   @ResponseStatus(HttpStatus.OK)
   public LoginResponse login(@Validated @RequestBody LoginRequest loginRequest) {
      LoginResponse loginResponse = new LoginResponse();
      if(!loginRequest.getReCaptcha().isEmpty()) {
         loginResponse.setDataRecaptchaExist(true);
         LoginValidatedRequest loginValidatedRequest = setToLoginValidatedRequest(loginRequest);
         Optional<UserBean> optionalUserBean = userService.login(loginValidatedRequest);

         if (optionalUserBean.isPresent()) {
            UserBean userBean = optionalUserBean.get();
            loginResponse.setSuccess(true);
            sessionComponent.create(String.valueOf(userBean.getId()));
         }
      } else {
         loginResponse.setDataRecaptchaExist(false);
      }
      return loginResponse;
   }

   @GetMapping(path = "/logout")
   @ResponseStatus(HttpStatus.OK)
   public void logout() {
      sessionComponent.deleteSession();
   }

   @GetMapping(path = "/profile")
   @ResponseStatus(HttpStatus.OK)
   public GetProfileResponse getProfile() {
      GetProfileResponse getProfileResponse = new GetProfileResponse();
      String userId = sessionComponent.getUser();
      if(userId != null) {
         Optional<UserBean> optionalUserBean = userService.findById(Long.parseLong(userId));
         UserLocalizationBean userLocalizationBean = userLocalizationService.getUserLocation(Long.parseLong(userId));
         UserBean userBean = optionalUserBean.get();
         UserImageBean userImageBean = userImageService.findProfilePicture(userBean.getId());
         getProfileResponse.setId(userBean.getId());
         getProfileResponse.setFirstName(userBean.getFirstName());
         getProfileResponse.setLastName(userBean.getLastName());
         getProfileResponse.setLanguage(userBean.getLanguage());
         getProfileResponse.setPhoneNumber(userBean.getPhoneNumber());
         getProfileResponse.setPicture(userImageBean == null ? null : new UserProfilePicture(userImageBean.getId(),
                 buildProfileImage(userImageBean.getUserId(), userImageBean.getId())));
         if(userLocalizationBean != null) {
            getProfileResponse.setCityId(userLocalizationBean.getCityId());
            getProfileResponse.setCountryId(userLocalizationBean.getCountryId());
         }
         getProfileResponse.setSuccess(true);

      }

      return getProfileResponse;
   }

   @PutMapping(path = "/profile")
   @ResponseStatus(HttpStatus.OK)
   public GetProfileResponse editUserProfile(@Validated @RequestBody EditProfileRequest editProfileRequest) {

      GetProfileResponse getProfileResponse = new GetProfileResponse();
      String userId = sessionComponent.getUser();
      if (userId != null) {
         UserBean userBean = userService.updateProfile(Long.parseLong(userId), editProfileRequest);

         AddUserLocationRequest addUserLocationRequest = new AddUserLocationRequest();
         addUserLocationRequest.setCountryId(editProfileRequest.getCountryId());
         addUserLocationRequest.setCityId(editProfileRequest.getCityId());
         addUserLocationRequest.setStateId(editProfileRequest.getStateId());
         UserLocalizationBean userLocalizationBean = userLocalizationService.saveOrUpdateUserLocation(userBean, addUserLocationRequest);

         getProfileResponse.setFirstName(userBean.getFirstName());
         getProfileResponse.setLastName(userBean.getLastName());
         getProfileResponse.setLanguage(userBean.getLanguage());
         getProfileResponse.setPhoneNumber(userBean.getPhoneNumber());
         getProfileResponse.setCityId(userLocalizationBean.getCityId());
         getProfileResponse.setCountryId(userLocalizationBean.getCountryId());
         getProfileResponse.setSuccess(true);
      }
      return getProfileResponse;
   }
   @PutMapping(path = "/password")
   @ResponseStatus(HttpStatus.OK)
   public ChangePasswordResponse changePasswordResponse(@Validated @RequestBody ChangePasswordRequest changePasswordRequest) {

      ChangePasswordResponse changePasswordResponse = new ChangePasswordResponse();
      String userId = sessionComponent.getUser();
      if (userId != null) {
         UserBean userBean = userService.findById(Long.parseLong(userId)).get();
         if (changePasswordRequest.getOldPassword().equals(userBean.getHashPassword())){
            userService.changePassword(changePasswordRequest.getNewPassword(), userBean);
            changePasswordResponse.setSuccess(true);
         }
         else{
            changePasswordResponse.setSuccess(false);
         }

      }
      return changePasswordResponse;
   }

   private LoginValidatedRequest setToLoginValidatedRequest(LoginRequest loginRequest){
      return LoginValidatedRequest.builder()
              .emailAddress(loginRequest.getEmailAddress())
              .password(loginRequest.getPassword())
              .build();
   }

   private AddUserValidatedRequest setToAddUserValidatedRequest(AddUserRequest addUserRequest){
      return AddUserValidatedRequest.builder()
              .emailAddress(addUserRequest.getEmailAddress())
              .firstName(addUserRequest.getFirstName())
              .lastName(addUserRequest.getLastName())
              .password(addUserRequest.getPassword())
              .build();
   }
}
