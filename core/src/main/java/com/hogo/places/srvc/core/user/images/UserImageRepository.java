package com.hogo.places.srvc.core.user.images;


import java.util.Optional;

public interface UserImageRepository {
   UserImageBean save(UserImageBean userImageBean);
   Optional<UserImageBean> findByClientId(String clientId);
   Optional<UserImageBean> findById(Long id);
   Optional<UserImageBean> findProfilePicture(Long userId);
   Optional<UserImageBean> findUserIdAndIdProfilePicture(Long userId, Long imageId);
}
