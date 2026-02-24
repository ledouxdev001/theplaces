package com.hogo.places.srvc.controller.system;

import com.hogo.places.srvc.controller.system.state.city.CityEditorRequest;
import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.system.country.UpdateCityDescriptionEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateCityEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateCityImageRequest;
import com.hogo.places.srvc.core.system.country.UpdateCountryEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateStateDescriptionEditorRequest;
import com.hogo.places.srvc.core.system.country.UpdateStateEditorRequest;
import com.hogo.places.srvc.core.system.country.zone.TimeZoneRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/countries/transfer", produces = MediaType.APPLICATION_JSON_VALUE)
public class CountryEditorController {
   private CountryService countryService;

   public CountryEditorController(CountryService countryService) {
      this.countryService = countryService;
   }

   @PostMapping(path = "")
   @ResponseStatus(HttpStatus.CREATED)
   public void updateCountries(@Validated @RequestBody List<CountryEditorRequest> countryEditorRequests){
      List<UpdateCountryEditorRequest> editorRequests = buildUpdateEditor(countryEditorRequests);
      countryService.updateCountriesData(editorRequests);
   }

   private List<UpdateCountryEditorRequest> buildUpdateEditor(List<CountryEditorRequest> countryEditorRequests){
      List<UpdateCountryEditorRequest> editorRequests = countryEditorRequests.stream()
              .map(countryRequest -> UpdateCountryEditorRequest.builder()
                      .id(countryRequest.getId())
                      .code(countryRequest.getCode())
                      .alphaCode2(countryRequest.getAlphaCode2())
                      .alphaCode3(countryRequest.getAlphaCode3())
                      .timeFormat(countryRequest.getTimeFormat())
                      .dateFormat(countryRequest.getDateFormat())
                      .nameEn(countryRequest.getNameEn())
                      .nameFr(countryRequest.getNameFr())
                      .latitude(countryRequest.getLatitude())
                      .longitude(countryRequest.getLongitude())
                      .defaultCurrencyId(countryRequest.getDefaultCurrencyId())
                      .enabled(countryRequest.isEnabled())
                      .timeZones(buildTimeZones(countryRequest))
                      .stateEditors(countryRequest.getStateEditors()
                              .stream()
                              .map(state -> UpdateStateEditorRequest.builder()
                                      .id(state.getId())
                                      .countryId(countryRequest.getId())
                                      .code(state.getCode())
                                      .enabled(state.isEnabled())
                                      .descriptions(state.getDescriptions()
                                              .stream()
                                              .map(stateDesc -> UpdateStateDescriptionEditorRequest.builder()
                                                      .id(stateDesc.getId())
                                                      .name(stateDesc.getName())
                                                      .language(stateDesc.getLanguage())
                                                      .stateId(state.getId())
                                                      .build())
                                              .collect(Collectors.toList()))
                                      .cityEditors(state.getCityEditors()
                                              .stream()
                                              .map(city -> UpdateCityEditorRequest.builder()
                                                      .id(city.getId())
                                                      .stateId(state.getId())
                                                      .image(city.getImage())
                                                      .code(city.getCode())
                                                      .enabled(city.isEnabled())
                                                      .images(buildCityImageRequest(city))
                                                      .descriptions(city.getDescriptions()
                                                              .stream()
                                                              .map(cityDesc -> UpdateCityDescriptionEditorRequest.builder()
                                                                      .id(cityDesc.getId())
                                                                      .cityId(city.getId())
                                                                      .name(cityDesc.getName())
                                                                      .language(cityDesc.getLanguage())
                                                                      .build())
                                                              .collect(Collectors.toList()))
                                                      .build())
                                              .collect(Collectors.toList()))
                                      .build())
                              .collect(Collectors.toList()))
                      .build())
              .collect(Collectors.toList());
      return editorRequests;
   }

   private List<TimeZoneRequest> buildTimeZones(CountryEditorRequest countryRequest) {
      return countryRequest.getTimeZones().stream()
              .map(request -> TimeZoneRequest.builder()
                      .id(request.getId())
                      .countryId(request.getCountryId())
                      .zoneName(request.getZoneName())
                      .gmtOffset(request.getGmtOffset())
                      .gmtOffsetName(request.getGmtOffsetName())
                      .abbreviation(request.getAbbreviation())
                      .tzName(request.getTzName())
                      .deleted(request.isDeleted())
                      .build())
              .collect(Collectors.toList());
   }

   private List<UpdateCityImageRequest> buildCityImageRequest(CityEditorRequest cityEditorRequest){
      if(!cityEditorRequest.getImages().isEmpty()){
         return cityEditorRequest.getImages()
                 .stream()
                 .map(cityImage -> UpdateCityImageRequest.builder()
                         .id(cityImage.getId())
                         .cityId(cityImage.getCityId())
                         .clientId(cityImage.getClientId())
                         .extension(cityImage.getExtension())
                         .mimeType(cityImage.getMimeType())
                         .deleted(cityImage.isDeleted())
                         .originalName(cityImage.getOriginalName())
                         .build())
                 .collect(Collectors.toList());
      }
      return new ArrayList<>();
   }
}
