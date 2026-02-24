package com.hogo.places.srvc.controller.customer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.customer.CustomerBean;
import com.hogo.places.srvc.core.customer.CustomerRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql("/controller/db/customer/customer-create.sql")
class CustomerControllerTest implements WithAssertions {

   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private CustomerRepository customerRepository;

   @Test
   public void createCustomer_givenNoValueExpectBadRequest() throws Exception {
      CustomerRequest customerRequest = new CustomerRequest();
      MockHttpServletRequestBuilder requestBuilder = buildMock(null);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void createCustomer_givenValueExpectCreated() throws Exception {

      CustomerRequest customerRequest = new CustomerRequest();
      customerRequest.setName("Customer");
      customerRequest.setDisplayOrder(1);
      customerRequest.setLogo("/v1/logo");

      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(customerRequest));
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());

      List<CustomerBean> customerBeans = customerRepository.findByDeletedIsFalse();
      assertThat(customerBeans).isNotEmpty();
      assertThat(customerBeans.get(0).getName()).isEqualToIgnoringCase("Customer");
   }

   private MockMultipartHttpServletRequestBuilder buildMock(List<CustomerRequest> customerRequestList)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/customers");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(customerRequestList))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}