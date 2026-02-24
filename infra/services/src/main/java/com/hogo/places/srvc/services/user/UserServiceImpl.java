package com.hogo.places.srvc.services.user;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.user.AddUserValidatedRequest;
import com.hogo.places.srvc.core.user.EditProfileRequest;
import com.hogo.places.srvc.core.user.LoginValidatedRequest;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserLocalizationRepository;
import com.hogo.places.srvc.core.user.UserRepository;
import com.hogo.places.srvc.core.user.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

   private UserRepository userRepository;
   private UserLocalizationRepository userLocalizationRepository;

   public UserServiceImpl(UserRepository userRepository, UserLocalizationRepository userLocalizationRepository) {
      this.userRepository = userRepository;
      this.userLocalizationRepository = userLocalizationRepository;
   }

   @Override
   public Optional<UserBean> findById(Long id) {
      return userRepository.findById(id);
   }

   @Override
   public List<UserBean> findAll() {
      return userRepository.findAll();
   }

   @Transactional
   @Override
   public UserBean create(AddUserValidatedRequest addUserValidatedRequest, Language language) {
      UserBean userBean;
      Optional<UserBean> optionalUserBean = userRepository.findByEmailAddressContainsIgnoreCase(addUserValidatedRequest.getEmailAddress());
      if(optionalUserBean.isPresent()) {
         userBean = optionalUserBean.get();
      } else {
         userBean = new UserBean();
         userBean.setEnabled(true);
         userBean.setEmailAddress(addUserValidatedRequest.getEmailAddress());
         userBean.setFirstName(addUserValidatedRequest.getFirstName());
         userBean.setLastName(addUserValidatedRequest.getLastName());
         userBean.setHashPassword(addUserValidatedRequest.getPassword());
         userBean.setLanguage(language.getCode());
         userBean = userRepository.save(userBean);
      }
      return userBean;
   }

   @Override
   public Optional<UserBean> login(LoginValidatedRequest loginValidatedRequest) {
      return userRepository.findByEmailByHashPassword(loginValidatedRequest.getEmailAddress(),
              loginValidatedRequest.getPassword());
   }

   @Override
   public UserBean updateProfile(Long userId, EditProfileRequest editProfileRequest){
      UserBean userBean = userRepository.findById(userId).orElse(null);
      if(userBean != null) {
         if(editProfileRequest.getLastName() != null) {
            userBean.setLastName(editProfileRequest.getLastName());
         }
         if(editProfileRequest.getFirstName() != null) {
            userBean.setFirstName(editProfileRequest.getFirstName());
         }
         if(userBean.getPhoneNumber() == null || editProfileRequest.getPhoneNumber() != null ) {
            userBean.setPhoneNumber(editProfileRequest.getPhoneNumber());
         }
      }
      return userRepository.save(userBean);
   }

   public UserBean changePassword(String newPassword, UserBean userBean) {
      userBean.setHashPassword(newPassword);
      return userRepository.save(userBean);
   }

   @Override
   public Page<UserBean> getAllResearchedUsers(String name, Pageable pageable) {
      return userRepository.findAllResearchedUsers(name, pageable);
   }

   @Override
   public void delete(Long userId) {
      Optional<UserBean> optional = userRepository.findById(userId);
      if(optional.isEmpty()){
         throw new ResourceNotFound("UserBean with id >>> ("+ userId+") not found.");
      }

      UserBean userBean = optional.get();
      userBean.setDeleted(true);
      userRepository.save(userBean);
   }

   @Override
   public void enable(Long userId) {
      Optional<UserBean> optional = userRepository.findById(userId);
      if(optional.isEmpty()){
         throw new ResourceNotFound("UserBean with id >>> ("+ userId+") not found.");
      }

      UserBean userBean = optional.get();
      userBean.setEnabled(true);
      userRepository.save(userBean);
   }

   @Override
   public void disable(Long userId) {
      Optional<UserBean> optional = userRepository.findById(userId);
      if(optional.isEmpty()){
         throw new ResourceNotFound("UserBean with id >>> ("+ userId+") not found.");
      }

      UserBean userBean = optional.get();
      userBean.setEnabled(false);
      userRepository.save(userBean);
   }
}
