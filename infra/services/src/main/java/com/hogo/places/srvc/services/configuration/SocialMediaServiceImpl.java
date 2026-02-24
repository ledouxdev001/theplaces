package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.social.AddSocialMediaRequest;
import com.hogo.places.srvc.core.configuration.social.SocialMediaBean;
import com.hogo.places.srvc.core.configuration.social.SocialMediaRepository;
import com.hogo.places.srvc.core.configuration.social.SocialMediaService;

import java.util.List;
import java.util.Optional;

public class SocialMediaServiceImpl implements SocialMediaService {
    private SocialMediaRepository socialMediaRepository;

    public SocialMediaServiceImpl(SocialMediaRepository socialMediaRepository) {
        this.socialMediaRepository = socialMediaRepository;
    }

    @Override
    public List<SocialMediaBean> findVisibleIsTrue() {
        return socialMediaRepository.findAll();
    }

    @Override
    public Optional<SocialMediaBean> findById(String id) {
        return socialMediaRepository.findByIdIgnoreCase(id);
    }

    @Override
    public void save(List<AddSocialMediaRequest> requests) {
        requests.forEach(addSocialMedia->{
            SocialMediaBean socialMediaBean = socialMediaRepository.findByIdIgnoreCase(addSocialMedia.getSocialMediaType().getType()).orElse(null);
            if(socialMediaBean == null){
                socialMediaBean = new SocialMediaBean();
                socialMediaBean.setId(addSocialMedia.getSocialMediaType().getType().toLowerCase());
            }
            socialMediaBean.setType(addSocialMedia.getSocialMediaType());
            socialMediaBean.setIcon(addSocialMedia.getIcon());
            socialMediaBean.setVisible(addSocialMedia.isVisible());
            socialMediaRepository.save(socialMediaBean);
          }
        );
    }
}
