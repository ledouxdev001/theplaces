package com.hogo.places.srvc.core.system.country;

import java.util.Optional;

public interface CityImageRepository {
   CityImageBean save(CityImageBean cityImageBean);
   Optional<CityImageBean> findByCityIdAndId(Long cityId, Long imageId);
   Optional<CityImageBean> findByCityIdAndDeletedIsFalse(Long cityId);
}
