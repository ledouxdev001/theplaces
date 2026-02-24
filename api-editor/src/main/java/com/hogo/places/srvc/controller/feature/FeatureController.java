package com.hogo.places.srvc.controller.feature;

import com.hogo.places.srvc.core.feature.AddFeatureDescriptionRequest;
import com.hogo.places.srvc.core.feature.AddFeatureRequest;
import com.hogo.places.srvc.core.feature.FeatureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/features", produces = MediaType.APPLICATION_JSON_VALUE)
public class FeatureController {

   private final FeatureService featureService;

   public FeatureController(FeatureService featureService) {
      this.featureService = featureService;
   }

   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public void save(@Validated @RequestBody List<FeatureRequest> featureRequests){
      List<AddFeatureRequest> requests = featureRequests.stream()
              .map(featureRequest -> {
                 AddFeatureRequest addFeatureRequest = new AddFeatureRequest();
                 addFeatureRequest.setId(featureRequest.getId());
                 addFeatureRequest.setCode(featureRequest.getCode());
                 addFeatureRequest.setIcon(featureRequest.getIcon());
                 addFeatureRequest.setVisible(featureRequest.isVisible());
                 addFeatureRequest.setDescriptions(featureRequest.getDescriptions().stream()
                         .map(r -> AddFeatureDescriptionRequest.builder()
                                         .id(r.getId())
                                          .name(r.getName())
                                          .description(r.getDescription())
                                          .language(r.getLanguage())
                                          .build()
                                          )
                         .collect(Collectors.toList()));

                 return addFeatureRequest;
              })
              .collect(Collectors.toList());

      featureService.save(requests);
   }
}
