package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateRepository;
import com.hogo.places.srvc.core.system.country.CountryStateService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryStateServiceImpl implements CountryStateService {

   private CountryStateRepository countryStateRepository;

   public CountryStateServiceImpl(CountryStateRepository countryStateRepository) {
      this.countryStateRepository = countryStateRepository;
   }

   @Override
   public List<CountryStateBean> getStatesOfCountry(String countryId) {
      return countryStateRepository.findAllByCountryId(countryId);
   }

   @Override
   public Optional<CountryStateBean> findState(Long stateId) {
      return countryStateRepository.findById(stateId);
   }

   @Override
   public List<CountryStateBean> getAvailableStatesOfCountry(String countryId) {
      return countryStateRepository.findByCountryIdAndEnabledIsTrue(countryId);
   }
}
