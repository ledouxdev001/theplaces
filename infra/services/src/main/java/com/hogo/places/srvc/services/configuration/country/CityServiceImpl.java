package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityRepository;
import com.hogo.places.srvc.core.system.country.CityService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityServiceImpl implements CityService {

   private CityRepository cityRepository;

   public CityServiceImpl(CityRepository cityRepository) {
      this.cityRepository = cityRepository;
   }

   @Override
   public List<CityBean> getCityOfStates(Long StateId) {
      return cityRepository.findAllByStateId(StateId);
   }
   @Override
   public List<CityBean> getCitiesOfCountry(List<Long> states) {
      return cityRepository.getCitiesOfCountry(states);
   }

   @Override
   public Optional<CityBean> findCity(Long cityId) {
      return cityRepository.findById(cityId);
   }

   public CityBean findById(Long cityId) {
      return cityRepository.findById(cityId).get();
   }

   @Override
   public List<CityBean> getAvailableCitiesOfState(Long stateId) {
      return cityRepository.findByStateIdAndEnabledIsTrue(stateId);
   }
}
