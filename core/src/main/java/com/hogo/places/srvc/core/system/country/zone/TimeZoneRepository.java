package com.hogo.places.srvc.core.system.country.zone;

import java.util.Optional;

public interface TimeZoneRepository {

   Optional<TimeZoneBean> findById(Long id);

   TimeZoneBean save(TimeZoneBean timeZoneBean);
}
