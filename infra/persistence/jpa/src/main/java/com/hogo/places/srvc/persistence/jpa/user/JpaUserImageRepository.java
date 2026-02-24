package com.hogo.places.srvc.persistence.jpa.user;

import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaUserImageRepository extends JpaRepository<UserImageBean, Long>, UserImageRepository {

   @Query("SELECT u FROM user_images u WHERE u.deleted = false and u.userId = :userId")
   Optional<UserImageBean> findProfilePicture(@Param("userId") Long userId);

   @Query("SELECT u FROM user_images u WHERE u.deleted = false and u.userId = :userId AND u.id = :imageId")
   Optional<UserImageBean> findUserIdAndIdProfilePicture(@Param("userId") Long userId, @Param("imageId") Long imageId);
}
