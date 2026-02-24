package com.hogo.places.srvc.services.user;

import com.hogo.places.srvc.core.user.AddUserLocationRequest;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserLocalizationBean;
import com.hogo.places.srvc.core.user.UserLocalizationRepository;
import com.hogo.places.srvc.core.user.UserLocalizationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserLocalizationServiceImpl implements UserLocalizationService {
   private UserLocalizationRepository userLocalizationRepository;

   public UserLocalizationServiceImpl(UserLocalizationRepository userLocalizationRepository) {
      this.userLocalizationRepository = userLocalizationRepository;
   }

   @Transactional
   @Override
   public UserLocalizationBean saveOrUpdateUserLocation(UserBean userBean, AddUserLocationRequest addUserLocationRequest) {

      Optional<UserLocalizationBean> userLocationBeanExist = userLocalizationRepository.findByUserId(userBean.getId());
         if(!userLocationBeanExist.isEmpty()){
            userLocalizationRepository.deleteByUserId(userBean.getId());
         }
         UserLocalizationBean  userLocalizationBean = new UserLocalizationBean();
         userLocalizationBean.setUserId(userBean.getId());
         userLocalizationBean.setCityId(addUserLocationRequest.getCityId());
         userLocalizationBean.setStateId(addUserLocationRequest.getStateId());
         userLocalizationBean.setCountryId(addUserLocationRequest.getCountryId());


      return userLocalizationRepository.save(userLocalizationBean);
   }

   @Override
   public UserLocalizationBean getUserLocation(Long userId) {
      return userLocalizationRepository.findByUserId(userId).orElse(null);
   }
}
