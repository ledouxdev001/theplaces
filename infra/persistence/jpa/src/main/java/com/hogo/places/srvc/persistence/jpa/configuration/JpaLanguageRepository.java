package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.configuration.Language.LanguageBean;
import com.hogo.places.srvc.core.configuration.Language.LanguageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaLanguageRepository extends JpaRepository<LanguageBean, String>, LanguageRepository {
}
