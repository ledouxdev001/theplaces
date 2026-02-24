package com.hogo.places.srvc.persistence.jpa.system;

import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaSystemPropertyRepository extends JpaRepository<SystemPropertyBean, String>, SystemPropertyRepository {
}
