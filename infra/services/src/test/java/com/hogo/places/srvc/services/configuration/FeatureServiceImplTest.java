package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.feature.AddFeatureDescriptionRequest;
import com.hogo.places.srvc.core.feature.AddFeatureRequest;
import com.hogo.places.srvc.core.feature.FeatureBean;
import com.hogo.places.srvc.core.feature.FeatureRepository;
import com.hogo.places.srvc.core.feature.FeatureService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FeatureServiceImplTest implements WithAssertions {

   @Mock
   private FeatureRepository featureRepository;
   private FeatureService featureService;
   @Captor
   private ArgumentCaptor<FeatureBean> featureBeanArgumentCaptor;
   private static final String FEATURE_ID = "accept_bank";

   @BeforeEach
   void setUp() {
      featureService = new FeatureServiceImpl(featureRepository);
   }

   @Test
   void save() {
      AddFeatureDescriptionRequest descriptions = AddFeatureDescriptionRequest.builder()
              .name("Security camera")
              .description("Security")
              .language(Language.EN)
              .build();
      AddFeatureRequest addFeatureRequest = AddFeatureRequest.builder()
              .id(FEATURE_ID)
              .code("code")
              .descriptions(List.of(descriptions))
              .build();
      when(featureRepository.findByIdIgnoreCase(anyString())).thenReturn(Optional.empty());
      when(featureRepository.saveAndFlush(any(FeatureBean.class))).thenAnswer(inv -> inv.getArgument(0));
      when(featureRepository.save(any(FeatureBean.class))).thenAnswer(inv -> inv.getArgument(0));

      featureService.save(List.of(addFeatureRequest));

      verify(featureRepository, times(1)).save(featureBeanArgumentCaptor.capture());
      FeatureBean featureCaptor = featureBeanArgumentCaptor.getValue();
      assertThat(featureCaptor.getDescriptions().get(Language.EN).getName()).isEqualToIgnoringCase("Security camera");
      assertThat(featureCaptor.getId()).isEqualTo(FEATURE_ID);
   }
}