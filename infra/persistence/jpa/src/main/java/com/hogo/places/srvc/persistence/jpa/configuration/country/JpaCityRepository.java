package com.hogo.places.srvc.persistence.jpa.configuration.country;

import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JpaCityRepository extends JpaRepository<CityBean,Long>, CityRepository {
   @Query("SELECT c FROM cities c WHERE c.stateId IN (:states)")
   List<CityBean> getCitiesOfCountry(@Param("states") List<Long> states);
}
