package com.hogo.places.srvc.core.system.country;

import java.util.List;
import java.util.Optional;

public interface CurrenciesRepository{
   List<CurrenciesBean> getAvailableCurrencies();
   void deleteAll();

   CurrenciesBean save(CurrenciesBean currenciesBean);

   List<CurrenciesBean> findAll();

   Optional<CurrenciesBean> findById(String id);
}
