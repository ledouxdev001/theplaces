package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.system.country.AddCurrencyRequest;
import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CurrenciesServiceImplTest implements WithAssertions {

   @Mock
   private CurrenciesRepository currenciesRepository;
   private CurrenciesServiceImpl currenciesService;
   @Captor
   private ArgumentCaptor<CurrenciesBean> currenciesBeanArgumentCaptor;

   @BeforeEach
   void setUp() {
      currenciesService = new CurrenciesServiceImpl(currenciesRepository);
   }

   @Test
   void save() {
      //arrange
      AddCurrencyRequest addCurrency = new AddCurrencyRequest();
      addCurrency.setId("80");
      addCurrency.setName("dollar cad");
      addCurrency.setIso("iso");
      addCurrency.setSymbol("$");
      addCurrency.setCode("cad");
      when(currenciesRepository.findById(anyString())).thenReturn(Optional.empty());
      when(currenciesRepository.save(any(CurrenciesBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      //act
      currenciesService.save(List.of(addCurrency));

      //assert
      verify(currenciesRepository).save(currenciesBeanArgumentCaptor.capture());
      assertThat(currenciesBeanArgumentCaptor.getValue().getId()).isEqualTo("80");
      assertThat(currenciesBeanArgumentCaptor.getValue().getCode()).isEqualTo("cad");
      assertThat(currenciesBeanArgumentCaptor.getValue().getIso()).isEqualTo("iso");
   }
}