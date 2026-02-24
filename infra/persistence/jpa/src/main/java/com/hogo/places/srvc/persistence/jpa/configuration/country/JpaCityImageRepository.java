package com.hogo.places.srvc.persistence.jpa.configuration.country;

import com.hogo.places.srvc.core.system.country.CityImageBean;
import com.hogo.places.srvc.core.system.country.CityImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCityImageRepository extends JpaRepository<CityImageBean, Long>, CityImageRepository {
}
