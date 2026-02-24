package com.hogo.places.srvc.persistence.jpa.user;

import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaUserRepository extends JpaRepository<UserBean, Long>, UserRepository {

   @Query("SELECT c FROM users c WHERE c.emailAddress = lower(:email_address) AND c.hashPassword = :hash_password AND c.deleted = false")
   Optional<UserBean> findByEmailByHashPassword(@Param("email_address") String email, @Param("hash_password") String password);

   @Query("SELECT DISTINCT u " +
           "FROM users u " +
           "WHERE (:name is null or lower(REPLACE(u.firstName,' ','')) LIKE %:name% or " +
                  "lower(REPLACE(u.lastName,' ','')) LIKE %:name% or " +
                  "lower(CONCAT(REPLACE(u.firstName,' ',''), REPLACE(u.lastName,' ',''))) LIKE %:name%) " +
           "AND u.deleted=false")
   Page<UserBean> findAllResearchedUsers(@Param("name") String name, Pageable pageable);
}
