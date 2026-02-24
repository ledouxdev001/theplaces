package com.hogo.places.srvc.controller.customer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/customer/customer-create.sql", "/controller/db/customer/customer-insert.sql"})
class GetCustomerControllerIT {

   @Autowired
   private MockMvc mockMvc;

   @Test
   public void get_customers_givenValueExpectedOk() throws Exception{
      MockHttpServletRequestBuilder requestBuilder = buildMock();

      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isOk());
      resultActions.andExpect(jsonPath("$.customers[0].id").isNumber());
      resultActions.andExpect(jsonPath("$.customers[0].name").value("Guinness"));
      resultActions.andExpect(jsonPath("$.customers[0].displayOrder").value(1));
      resultActions.andExpect(jsonPath("$.customers[0].logo").value("/v1/customers/1/images/1"));
      resultActions.andExpect(jsonPath("$.customers[1].name").value("Hogo"));
      resultActions.andExpect(jsonPath("$.customers[1].displayOrder").value(3));
   }

   private MockHttpServletRequestBuilder buildMock() throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = get("/v1/customers");
      requestBuilder.accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }

}