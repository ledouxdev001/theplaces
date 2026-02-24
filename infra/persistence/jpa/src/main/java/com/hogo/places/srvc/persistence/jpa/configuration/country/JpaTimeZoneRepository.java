package com.hogo.places.srvc.persistence.jpa.configuration.country;

import com.hogo.places.srvc.core.system.country.zone.TimeZoneBean;
import com.hogo.places.srvc.core.system.country.zone.TimeZoneRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaTimeZoneRepository extends JpaRepository<TimeZoneBean, Long>, TimeZoneRepository {
}
