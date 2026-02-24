package com.hogo.places.srvc.core.configuration.social;

import java.util.List;
import java.util.Optional;

public interface SocialMediaService {
    List<SocialMediaBean> findVisibleIsTrue();
    Optional<SocialMediaBean> findById(String id);
    void save(List<AddSocialMediaRequest> requests);
}
