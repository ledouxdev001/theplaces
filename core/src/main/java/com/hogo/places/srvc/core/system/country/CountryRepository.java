package com.hogo.places.srvc.core.system.country;

import java.util.List;
import java.util.Optional;

public interface CountryRepository {
   List<CountryBean> findAll();
   Optional<CountryBean> findById(String countryId);
   CountryBean save(CountryBean countryBean);
   CountryBean saveAndFlush(CountryBean countryBean);
   void deleteAllInBatch();
}
