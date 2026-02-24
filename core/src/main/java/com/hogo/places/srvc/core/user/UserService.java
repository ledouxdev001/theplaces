package com.hogo.places.srvc.core.user;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserService {
   Optional<UserBean> findById(Long id);
   List<UserBean> findAll();
   UserBean create(AddUserValidatedRequest addUserValidatedRequest, Language language);
   Optional<UserBean> login(LoginValidatedRequest loginValidatedRequest);
   UserBean updateProfile(Long userId, EditProfileRequest editProfileRequest);
   UserBean changePassword(String newPassword, UserBean userBean);
   Page<UserBean> getAllResearchedUsers(String name, Pageable pageable);
   void delete(Long userId);
   void enable(Long userId);
   void disable(Long userId);
}
