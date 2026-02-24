package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.configuration.social.SocialMediaBean;
import com.hogo.places.srvc.core.configuration.social.SocialMediaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaSocialMediaRepository extends JpaRepository<SocialMediaBean, Long>, SocialMediaRepository {
}
