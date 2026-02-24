package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.configuration.faq.FaqBean;
import com.hogo.places.srvc.core.configuration.faq.FaqRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaFaqRepository extends JpaRepository<FaqBean, Long>, FaqRepository {
}
