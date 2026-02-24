package com.hogo.places.srvc.core.user;

import java.util.Optional;

public interface UserLocalizationRepository {
   UserLocalizationBean save(UserLocalizationBean userLocalizationBean);
   Optional<UserLocalizationBean> findByUserId(Long userId);
   void deleteByUserId(Long userId);
}
