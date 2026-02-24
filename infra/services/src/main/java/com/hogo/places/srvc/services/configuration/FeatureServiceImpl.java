package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.feature.AddFeatureDescriptionRequest;
import com.hogo.places.srvc.core.feature.AddFeatureRequest;
import com.hogo.places.srvc.core.feature.FeatureBean;
import com.hogo.places.srvc.core.feature.FeatureDescriptionBean;
import com.hogo.places.srvc.core.feature.FeatureRepository;
import com.hogo.places.srvc.core.feature.FeatureService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class FeatureServiceImpl implements FeatureService {
    private FeatureRepository featureRepository;

    public FeatureServiceImpl(FeatureRepository featureRepository) {
        this.featureRepository = featureRepository;
    }

    @Override
    public List<FeatureBean> findAvailable() {
        return featureRepository.findAvailable();
    }

    @Override
    public Optional<FeatureBean> findById(Long featureId){
        return featureRepository.findById(featureId);
    }

    @Override
    public void save(List<AddFeatureRequest> requests) {
        requests.forEach(addFeatureRequest -> {
            FeatureBean featureBean = featureRepository.findByIdIgnoreCase(addFeatureRequest.getId()).orElse(null);
            if(featureBean == null){
                featureBean = new FeatureBean();
                featureBean.setId(addFeatureRequest.getId());
            }
            featureBean.setIcon(addFeatureRequest.getIcon());
            featureBean.setCode(addFeatureRequest.getCode());
            featureBean.setVisible(addFeatureRequest.isVisible());
            featureBean = featureRepository.saveAndFlush(featureBean);

            for (AddFeatureDescriptionRequest addFeatureDescriptionRequest :
            addFeatureRequest.getDescriptions()){
                FeatureDescriptionBean featureDescriptionBean = featureBean.getDescriptions().get(addFeatureDescriptionRequest.getLanguage());
                if(featureDescriptionBean == null){
                    featureDescriptionBean = new FeatureDescriptionBean();
                    featureDescriptionBean.setId(addFeatureDescriptionRequest.getId());
                    featureDescriptionBean.setFeatureId(featureBean.getId());
                    featureDescriptionBean.setLanguage(addFeatureDescriptionRequest.getLanguage());
                }
                featureDescriptionBean.setName(addFeatureDescriptionRequest.getName());
                featureDescriptionBean.setDescription(addFeatureDescriptionRequest.getDescription());
                featureBean.addDescription(featureDescriptionBean);
            }
           featureRepository.save(featureBean);
        });
    }
}
