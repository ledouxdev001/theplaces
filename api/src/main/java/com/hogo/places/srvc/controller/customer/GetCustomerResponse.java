package com.hogo.places.srvc.controller.customer;

import java.util.List;

public class GetCustomerResponse {
   private List<CustomerDto> customers;

   public List<CustomerDto> getCustomers() {
      return customers;
   }

   public void setCustomers(List<CustomerDto> customers) {
      this.customers = customers;
   }
}
