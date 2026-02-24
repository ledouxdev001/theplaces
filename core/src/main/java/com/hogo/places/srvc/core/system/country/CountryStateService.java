package com.hogo.places.srvc.core.system.country;

import java.util.List;
import java.util.Optional;

public interface CountryStateService {
   List<CountryStateBean> getStatesOfCountry(String countryId);
   Optional<CountryStateBean> findState(Long stateId);
   List<CountryStateBean> getAvailableStatesOfCountry(String countryId);

}
