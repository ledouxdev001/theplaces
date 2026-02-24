package com.hogo.places.srvc.core.configuration.social;

import java.util.List;
import java.util.Optional;

public interface SocialMediaRepository {
   List<SocialMediaBean> findAll();
   Optional<SocialMediaBean> findByIdIgnoreCase(String id);

   SocialMediaBean save(SocialMediaBean socialMediaBean);
}
