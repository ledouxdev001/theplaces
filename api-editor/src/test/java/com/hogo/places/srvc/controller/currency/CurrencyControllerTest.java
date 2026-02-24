package com.hogo.places.srvc.controller.currency;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.system.country.CurrenciesBean;
import com.hogo.places.srvc.core.system.country.CurrenciesRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql("/controller/db/currency/currencies-create.sql")
class CurrencyControllerTest implements WithAssertions {
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private CurrenciesRepository currenciesRepository;

   @Test
   void save()  throws Exception{
      CurrencyRequest currencyRequest = new CurrencyRequest();
      currencyRequest.setId("850");
      currencyRequest.setName("dollar cad");
      currencyRequest.setCode("cad");
      currencyRequest.setIso("iso");
      currencyRequest.setSymbol("$");

      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(currencyRequest));

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isCreated());
      List<CurrenciesBean> currenciesBeans = currenciesRepository.findAll();
      assertThat(currenciesBeans).isNotEmpty();
      assertThat(currenciesBeans.get(0).getName()).isEqualTo("dollar cad");
      assertThat(currenciesBeans.get(0).getSymbol()).isEqualTo("$");
   }

   private MockHttpServletRequestBuilder buildMock(List<CurrencyRequest> languageRequests) throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/v1/currencies")
              .accept(MediaType.APPLICATION_JSON_VALUE)
              .contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(languageRequests));
      return requestBuilder;
   }
}