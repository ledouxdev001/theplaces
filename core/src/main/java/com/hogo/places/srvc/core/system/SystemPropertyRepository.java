package com.hogo.places.srvc.core.system;

import java.util.Optional;

public interface SystemPropertyRepository {
   Optional<SystemPropertyBean> findByName(String id);
}
