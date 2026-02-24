package com.hogo.places.srvc.core.feature;

import java.util.List;
import java.util.Optional;

public interface FeatureService {
    List<FeatureBean> findAvailable();
    Optional<FeatureBean> findById(Long featureId);
    void save(List<AddFeatureRequest> requests);
}
