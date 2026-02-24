package com.hogo.places.srvc.core.user;

public interface UserLocalizationService {
   UserLocalizationBean saveOrUpdateUserLocation(UserBean userBean, AddUserLocationRequest addUserLocationRequest);
   UserLocalizationBean getUserLocation(Long userId);
}
