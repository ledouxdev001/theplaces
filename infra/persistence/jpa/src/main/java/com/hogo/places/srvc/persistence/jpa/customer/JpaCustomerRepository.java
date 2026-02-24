package com.hogo.places.srvc.persistence.jpa.customer;

import com.hogo.places.srvc.core.customer.CustomerBean;
import com.hogo.places.srvc.core.customer.CustomerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCustomerRepository extends JpaRepository<CustomerBean, Long>, CustomerRepository {
}
