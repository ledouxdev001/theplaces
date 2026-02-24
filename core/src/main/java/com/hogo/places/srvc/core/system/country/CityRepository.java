package com.hogo.places.srvc.core.system.country;

import java.util.List;
import java.util.Optional;

public interface CityRepository {
   Optional<CityBean> findById(Long id);
   List<CityBean> findAllByStateId(Long id);
   List<CityBean> getCitiesOfCountry(List<Long> states);
   List<CityBean> findByStateIdAndEnabledIsTrue(Long stateId);

}
