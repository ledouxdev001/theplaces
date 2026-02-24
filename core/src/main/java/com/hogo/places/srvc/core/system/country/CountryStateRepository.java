package com.hogo.places.srvc.core.system.country;
import java.util.List;
import java.util.Optional;

public interface CountryStateRepository {
   Optional<CountryStateBean> findById(String id);
   Optional<CountryStateBean> findById(Long id);
   List<CountryStateBean> findAllByCountryId(String id);
   List<CountryStateBean> findByCountryIdAndEnabledIsTrue(String countryId);
}
