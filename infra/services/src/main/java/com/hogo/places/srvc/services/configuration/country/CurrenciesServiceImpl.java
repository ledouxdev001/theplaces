package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.system.country.AddCurrencyRequest;
import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesRepository;
import com.hogo.places.srvc.core.system.country.CurrenciesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrenciesServiceImpl implements CurrenciesService {
   private CurrenciesRepository currenciesRepository;

   public CurrenciesServiceImpl(CurrenciesRepository currenciesRepository) {
      this.currenciesRepository = currenciesRepository;
   }

   @Override
   public List<CurrenciesBean> findAll() {
      return currenciesRepository.getAvailableCurrencies();
   }

   @Override
   public void save(List<AddCurrencyRequest> currencyRequestList) {
     currencyRequestList.forEach(addCurrency -> {
        CurrenciesBean currenciesBean = currenciesRepository.findById(addCurrency.getCode()).orElse(null);
        if (currenciesBean == null) {
           currenciesBean = new CurrenciesBean();
           currenciesBean.setId(addCurrency.getId());
        }
        currenciesBean.setName(addCurrency.getName());
        currenciesBean.setCode(addCurrency.getCode());
        currenciesBean.setIso(addCurrency.getIso());
        currenciesBean.setSymbol(addCurrency.getSymbol());
        currenciesBean.setVisible(addCurrency.isVisible());
        currenciesRepository.save(currenciesBean);
     });
   }
}
