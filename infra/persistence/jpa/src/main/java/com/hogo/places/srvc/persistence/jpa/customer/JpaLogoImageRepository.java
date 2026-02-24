package com.hogo.places.srvc.persistence.jpa.customer;

import com.hogo.places.srvc.core.customer.LogoImageBean;
import com.hogo.places.srvc.core.customer.LogoImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaLogoImageRepository extends JpaRepository<LogoImageBean, Long>, LogoImageRepository {
}
