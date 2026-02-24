package com.hogo.places.srvc.core.customer;

import java.util.List;

public interface CustomerRepository {
   void deleteAll();

   CustomerBean save(CustomerBean customerBean);

   List<CustomerBean> findByDeletedIsFalse();

   List<CustomerBean> findByDeletedIsFalseAndEnabledIsTrue();
}
