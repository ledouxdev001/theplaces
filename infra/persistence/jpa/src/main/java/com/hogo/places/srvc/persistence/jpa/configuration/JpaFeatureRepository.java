package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.feature.FeatureBean;
import com.hogo.places.srvc.core.feature.FeatureRepository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaFeatureRepository extends JpaRepository<FeatureBean, Long>, FeatureRepository {

    @Query("SELECT f FROM features f WHERE f.deleted = false")
    List<FeatureBean> findAvailable();

}
