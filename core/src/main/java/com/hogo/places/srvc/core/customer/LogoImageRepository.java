package com.hogo.places.srvc.core.customer;

import java.util.Optional;

public interface LogoImageRepository {
   LogoImageBean save(LogoImageBean logoImageBean);
   void deleteAll();

   Optional<LogoImageBean> findByCustomerIdAndId(Long customerId, Long imageId);
}
