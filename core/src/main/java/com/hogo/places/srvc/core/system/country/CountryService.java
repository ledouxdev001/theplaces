package com.hogo.places.srvc.core.system.country;

import java.util.List;

public interface CountryService {
   List<CountryBean> getAllAvailable();
   CountryBean findCountry(String id);
   void updateCountriesData(List<UpdateCountryEditorRequest> updateEditorRequestList);
}
