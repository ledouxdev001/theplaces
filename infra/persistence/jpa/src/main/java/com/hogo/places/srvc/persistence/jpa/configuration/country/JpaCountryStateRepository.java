package com.hogo.places.srvc.persistence.jpa.configuration.country;

import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCountryStateRepository extends JpaRepository<CountryStateBean, Long>, CountryStateRepository {
}
