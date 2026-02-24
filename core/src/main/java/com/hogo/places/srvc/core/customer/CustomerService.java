package com.hogo.places.srvc.core.customer;

import java.util.List;

public interface CustomerService {
   void save(List<AddCustomerRequest> addCustomerRequestList);

   List<CustomerBean> getAllAvailable();
}
