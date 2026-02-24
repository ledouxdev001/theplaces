package com.hogo.places.srvc.core.system.country;

import java.util.List;

public interface CurrenciesService {
   List<CurrenciesBean> findAll();
   void save(List<AddCurrencyRequest> currencyRequestList);
}
