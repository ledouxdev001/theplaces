package com.hogo.places.srvc.persistence.jpa.user;

import com.hogo.places.srvc.core.user.UserLocalizationBean;
import com.hogo.places.srvc.core.user.UserLocalizationId;
import com.hogo.places.srvc.core.user.UserLocalizationRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaUserLocalizationRepository extends JpaRepository<UserLocalizationBean, UserLocalizationId>, UserLocalizationRepository {

}
