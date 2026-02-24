package com.hogo.places.srvc.controller.currency;

import com.hogo.places.srvc.core.system.country.AddCurrencyRequest;
import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/currencies", produces = MediaType.APPLICATION_JSON_VALUE)
public class CurrencyController {

   private final CurrenciesService currenciesService;

   public CurrencyController(CurrenciesService currenciesService) {
      this.currenciesService = currenciesService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void save(@Validated @RequestBody List<CurrencyRequest> currencyRequests) {

      List<AddCurrencyRequest> currencyRequestList = currencyRequests.stream()
                          .map(currencyRequest -> {
                             AddCurrencyRequest addCurrency = new AddCurrencyRequest();
                             addCurrency.setId(currencyRequest.getId());
                             addCurrency.setCode(currencyRequest.getCode());
                             addCurrency.setName(currencyRequest.getName());
                             addCurrency.setIso(currencyRequest.getIso());
                             addCurrency.setSymbol(currencyRequest.getSymbol());
                             addCurrency.setVisible(currencyRequest.isVisible());
                             return addCurrency;
                          })
                          .collect(Collectors.toList());

     currenciesService.save(currencyRequestList);
   }
}
