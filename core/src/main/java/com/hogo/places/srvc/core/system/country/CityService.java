package com.hogo.places.srvc.core.system.country;

import java.util.List;
import java.util.Optional;

public interface CityService {
   List<CityBean> getCityOfStates(Long StateId);
   Optional<CityBean> findCity(Long cityId);
   List<CityBean> getCitiesOfCountry(List<Long> states);
   CityBean findById(Long cityId);
   List<CityBean> getAvailableCitiesOfState(Long stateId);

}
