package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityDescriptionBean;
import com.hogo.places.srvc.core.system.country.CityImageRepository;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryRepository;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.system.country.UpdateCityDescriptionEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateCityEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateCountryEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateStateDescriptionEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateStateEditorRequest;
import com.hogo.places.srvc.core.system.country.zone.TimeZoneRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UpdateDataCountryServiceImplTest implements WithAssertions {

   @Captor
   private ArgumentCaptor<CountryBean> beanArgumentCaptor;
   @Mock
   private CountryRepository countryRepository;
   @Mock
   private CityImageRepository cityImageRepository;
   @Mock
   private TimeZoneRepository timeZoneRepository;
   private CountryService countryService;

   @BeforeEach
   void setUp() {
      countryService = new CountryServiceImpl(countryRepository, timeZoneRepository, cityImageRepository);
      CountryBean countryBean = new CountryBean();
      countryBean.setId("cameroon");
      countryBean.setCode("cmr");
      countryBean.setAlphaCode3("cmr");
      Mockito.when(countryRepository.saveAndFlush(Mockito.any(CountryBean.class))).thenReturn(countryBean);
      Mockito.when(countryRepository.findById(Mockito.anyString())).thenReturn(Optional.empty());
   }

   @Test
   void updateCountriesData() {
      UpdateCityDescriptionEditorRequest cityDescriptionOneFR = UpdateCityDescriptionEditorRequest.builder()
              .id(1L)
              .cityId(1L)
              .name("Douala")
              .language(Language.FR)
              .build();
      UpdateCityDescriptionEditorRequest cityDescriptionOneEN = UpdateCityDescriptionEditorRequest.builder()
              .id(2L)
              .cityId(1L)
              .name("Duala")
              .language(Language.EN)
              .build();

      UpdateCityEditorRequest cityEditorRequest = UpdateCityEditorRequest.builder()
              .id(1L)
              .stateId(1L)
              .code("DLA")
              .image("/v1/image")
              .descriptions(List.of(cityDescriptionOneFR, cityDescriptionOneEN))
              .build();

      UpdateStateDescriptionEditorRequest stateDescriptionOneFR = UpdateStateDescriptionEditorRequest.builder()
              .id(1L)
              .stateId(1L)
              .name("LITTORAL")
              .language(Language.FR)
              .build();
      UpdateStateDescriptionEditorRequest stateDescriptionOneEN = UpdateStateDescriptionEditorRequest.builder()
              .id(2L)
              .stateId(1L)
              .name("LITTORAL")
              .language(Language.EN)
              .build();

      UpdateStateEditorRequest stateEditorRequest = UpdateStateEditorRequest.builder()
              .id(1L)
              .countryId("cameroon")
              .code("DLA")
              .descriptions(List.of(stateDescriptionOneEN, stateDescriptionOneFR))
              .cityEditors(List.of(cityEditorRequest))
              .build();

      UpdateCountryEditorRequest countryEditorRequest = UpdateCountryEditorRequest.builder()
              .id("cameroon")
              .nameEn("Cameroon")
              .nameFr("Cameroun")
              .code("cmr")
              .alphaCode2("CM")
              .alphaCode3("CMR")
              .stateEditors(List.of(stateEditorRequest))
              .build();

      //City description
      CityDescriptionBean cityDescriptionEN = new CityDescriptionBean();
      cityDescriptionEN.setId(2L);
      cityDescriptionEN.setCityId(1L);
      cityDescriptionEN.setName("Duala");
      cityDescriptionEN.setLanguage(Language.EN);

      CityDescriptionBean cityDescriptionFR = new CityDescriptionBean();
      cityDescriptionFR.setId(1L);
      cityDescriptionFR.setCityId(1L);
      cityDescriptionFR.setName("Douala");
      cityDescriptionFR.setLanguage(Language.FR);

      Map<Language, CityDescriptionBean> cityDescriptionBeanMap = new HashMap<>();
      cityDescriptionBeanMap.put(cityDescriptionEN.getLanguage(), cityDescriptionEN);
      cityDescriptionBeanMap.put(cityDescriptionFR.getLanguage(), cityDescriptionFR) ;

      //cities
      CityBean cityBean =  CityBean.builder()
                            .id(1L)
                            .stateId(1L)
                            .code("DLA")
                            .descriptions(cityDescriptionBeanMap)
                            .image("/v1/image")
                            .build();


      countryService.updateCountriesData(List.of(countryEditorRequest));
      Mockito.verify(countryRepository).save(beanArgumentCaptor.capture());

      CountryBean countryBean = beanArgumentCaptor.getValue();
      assertThat(countryBean).isNotNull();
      assertThat(countryBean.getCode()).isEqualToIgnoringCase("cmr");
      assertThat(countryBean.getAlphaCode3()).isEqualToIgnoringCase("cmr");
      assertThat(countryBean.getStates()).containsKey(1L);
      assertThat(countryBean.getStates().get(1L).getCode()).isEqualToIgnoringCase("dla");
   }
}