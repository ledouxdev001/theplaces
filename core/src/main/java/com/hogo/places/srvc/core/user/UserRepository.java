package com.hogo.places.srvc.core.user;

import com.hogo.places.srvc.core.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
   Optional<UserBean> findById(Long id);
   List<UserBean> findAll();
   UserBean save(UserBean userBean);
   Optional<UserBean> findByEmailAddressContainsIgnoreCase(String emailAddress);

   Optional<UserBean> findByEmailByHashPassword(String email, String password);
   Page<UserBean> findAllResearchedUsers(String name, Pageable pageable);
}
