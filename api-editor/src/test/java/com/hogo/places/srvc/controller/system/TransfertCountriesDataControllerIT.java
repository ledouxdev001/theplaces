package com.hogo.places.srvc.controller.system;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.controller.system.state.CountryStateEditorRequest;
import com.hogo.places.srvc.controller.system.state.StateDescriptionRequest;
import com.hogo.places.srvc.controller.system.state.city.CityDescriptionRequest;
import com.hogo.places.srvc.controller.system.state.city.CityEditorRequest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityRepository;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryRepository;
import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Sql({"/controller/db/system/country-create.sql", "/controller/db/system/country-insert.sql"})
public class TransfertCountriesDataControllerIT extends AbstractRestControllerIntegrationTest {
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private CountryRepository countryRepository;

   @Autowired
   private CountryStateRepository countryStateRepository;

   @Autowired
   private CityRepository cityRepository;

   @Test
   public void updateCountriesData_givenValueExpectCreated() throws Exception {
      CityDescriptionRequest cityDescriptionRequestFR = new CityDescriptionRequest();
      cityDescriptionRequestFR.setId(1L);
      //cityDescriptionRequestFR.setCityId(1L);
      cityDescriptionRequestFR.setName("Douala");
      cityDescriptionRequestFR.setLanguage(Language.FR);

      CityDescriptionRequest cityDescriptionRequestEN = new CityDescriptionRequest();
      cityDescriptionRequestEN.setId(2L);
      //cityDescriptionRequestEN.setCityId(1L);
      cityDescriptionRequestEN.setName("Duala");
      cityDescriptionRequestEN.setLanguage(Language.EN);

      CityEditorRequest cityEditorRequest = new CityEditorRequest();
      cityEditorRequest.setId(1L);
      cityEditorRequest.setCode("DLA");
      cityEditorRequest.setImage("/v1/image");
      //cityEditorRequest.setStateId(1L);
      cityEditorRequest.setDescriptions(List.of(cityDescriptionRequestEN, cityDescriptionRequestFR));

      //state editor description
      StateDescriptionRequest stateDescriptionRequestFR = new StateDescriptionRequest();
      stateDescriptionRequestFR.setId(1L);
      //stateDescriptionRequestFR.setStateId(1L);
      stateDescriptionRequestFR.setLanguage(Language.FR);
      stateDescriptionRequestFR.setName("LITTORAL");

      StateDescriptionRequest stateDescriptionRequestEN = new StateDescriptionRequest();
      stateDescriptionRequestEN.setId(2L);
      //stateDescriptionRequestEN.setStateId(1L);
      stateDescriptionRequestEN.setLanguage(Language.EN);
      stateDescriptionRequestEN.setName("LITTORAL");

      //state editor request
      CountryStateEditorRequest countryStateEditorRequest = new CountryStateEditorRequest();
      countryStateEditorRequest.setId(1L);
      //countryStateEditorRequest.setCountryId("cameroon");
      countryStateEditorRequest.setCode("DLA");
      countryStateEditorRequest.setDescriptions(List.of(stateDescriptionRequestFR, stateDescriptionRequestEN));
      countryStateEditorRequest.setCityEditors(List.of(cityEditorRequest));

      //countries

      CountryEditorRequest countryEditorRequest = new CountryEditorRequest();
      countryEditorRequest.setId("cameroon");
      countryEditorRequest.setCode("cmr");
      countryEditorRequest.setNameEn("cameroon");
      countryEditorRequest.setNameFr("Cameroun");
      countryEditorRequest.setAlphaCode2("CM");
      countryEditorRequest.setAlphaCode3("CC");
      countryEditorRequest.setDefaultCurrencyId("950");
      countryEditorRequest.setStateEditors(List.of(countryStateEditorRequest));

      MockHttpServletRequestBuilder requestBuilder = buildMock(List.of(countryEditorRequest));
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isCreated());
      //resultActions.andExpect(jsonPath("$.id").isNumber());

      List<CountryBean> countryBeans = countryRepository.findAll();
      assertThat(countryBeans).isNotEmpty();
      assertThat(countryBeans.size()).isEqualTo(1);
      assertThat(countryBeans.get(0).getId()).isEqualToIgnoringCase("cameroon");
      assertThat(countryBeans.get(0).getCode()).isEqualToIgnoringCase("cmr");
      assertThat(countryBeans.get(0).getNameEn()).isEqualToIgnoringCase("Cameroon");
      assertThat(countryBeans.get(0).getNameFr()).isEqualToIgnoringCase("Cameroun");

      assertThat(countryBeans.get(0).getAlphaCode3()).isEqualToIgnoringCase("cc");
      assertThat(countryBeans.get(0).getAlphaCode2()).isEqualToIgnoringCase("cm");
      assertThat(countryBeans.get(0).getDefaultCurrencyId()).isEqualToIgnoringCase("950");

      List<CountryStateBean> countryStateBeans = countryStateRepository.findAllByCountryId(countryBeans.get(0).getId());
      assertThat(countryStateBeans).isNotEmpty();
      assertThat(countryStateBeans.size()).isEqualTo(1);
      assertThat(countryStateBeans.get(0).getCode()).isEqualToIgnoringCase("dla");
      assertThat(countryStateBeans.get(0).getCountryId()).isEqualToIgnoringCase("cameroon");
      assertThat(countryStateBeans.get(0).getDescriptions()).containsKey(Language.FR);
      assertThat(countryStateBeans.get(0).getDescriptions().get(Language.FR).getName()).isEqualToIgnoringCase("littoral");

      List<CityBean> cityBeans = cityRepository.findAllByStateId(countryStateBeans.get(0).getId());
      assertThat(cityBeans).isNotEmpty();
      assertThat(cityBeans.size()).isEqualTo(1);
      assertThat(cityBeans.get(0).getStateId()).isEqualTo(1L);
      assertThat(cityBeans.get(0).getCode()).isEqualToIgnoringCase("dla");
      assertThat(cityBeans.get(0).getDescriptions()).containsKey(Language.EN);
      assertThat(cityBeans.get(0).getDescriptions().get(Language.EN).getName()).isEqualToIgnoringCase("duala");
   }


   private MockHttpServletRequestBuilder buildMock(List<CountryEditorRequest> countryEditorRequest)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = post("/v1/countries/transfer");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(countryEditorRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      return requestBuilder;
   }
}
