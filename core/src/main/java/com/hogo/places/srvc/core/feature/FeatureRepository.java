package com.hogo.places.srvc.core.feature;

import java.util.List;
import java.util.Optional;

public interface FeatureRepository {
   List<FeatureBean> findAvailable();
   Optional<FeatureBean> findById(Long id);
   Optional<FeatureBean> findByIdIgnoreCase(String id);

   FeatureBean saveAndFlush(FeatureBean featureBean);

   FeatureBean save(FeatureBean featureBean);
}
