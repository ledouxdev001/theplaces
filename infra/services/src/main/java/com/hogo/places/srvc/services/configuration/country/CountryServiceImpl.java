package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.system.country.CityBean;
import com.hogo.places.srvc.core.system.country.CityDescriptionBean;
import com.hogo.places.srvc.core.system.country.CityImageBean;
import com.hogo.places.srvc.core.system.country.CityImageRepository;
import com.hogo.places.srvc.core.system.country.CountryBean;
import com.hogo.places.srvc.core.system.country.CountryRepository;
import com.hogo.places.srvc.core.system.country.CountryService;
import com.hogo.places.srvc.core.system.country.CountryStateBean;
import com.hogo.places.srvc.core.system.country.CountryStateDescriptionBean;
import com.hogo.places.srvc.core.system.country.UpdateCountryEditorRequest;
import com.hogo.places.srvc.core.system.country.zone.TimeZoneBean;
import com.hogo.places.srvc.core.system.country.zone.TimeZoneRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

   private CountryRepository countryRepository;
   private TimeZoneRepository timeZoneRepository;
   private CityImageRepository cityImageRepository;

   public CountryServiceImpl(CountryRepository countryRepository, TimeZoneRepository timeZoneRepository,
                             CityImageRepository cityImageRepository) {
      this.countryRepository = countryRepository;
      this.timeZoneRepository = timeZoneRepository;
      this.cityImageRepository = cityImageRepository;
   }

   @Override
   public List<CountryBean> getAllAvailable() {
      return countryRepository.findAll();
   }

   @Override
   public CountryBean findCountry(String id) {
      return countryRepository.findById(id).orElse(null);
   }

   @Override
   @Transactional
   public void updateCountriesData(List<UpdateCountryEditorRequest> updateEditorRequestList) {
      updateEditorRequestList.forEach(countryEditor -> {
         CountryBean countryBean = countryRepository.findById(countryEditor.getId()).orElse(null);
         if (countryBean == null){
            countryBean = new CountryBean();
            countryBean.setId(countryEditor.getId());
         }
         countryBean.setCode(countryEditor.getCode());
         countryBean.setAlphaCode2(countryEditor.getAlphaCode2());
         countryBean.setAlphaCode3(countryEditor.getAlphaCode3());
         countryBean.setNameFr(countryEditor.getNameFr());
         countryBean.setNameEn(countryEditor.getNameEn());
         countryBean.setLatitude(countryEditor.getLatitude());
         countryBean.setLongitude(countryEditor.getLongitude());
         countryBean.setDateFormat(countryEditor.getDateFormat());
         countryBean.setDefaultCurrencyId(countryEditor.getDefaultCurrencyId());
         countryBean.setTimeFormat(countryEditor.getTimeFormat());
         countryBean.setEnabled(countryEditor.isEnabled());

         countryBean = countryRepository.saveAndFlush(countryBean);

         CountryBean finalCountryBean = countryBean;
         countryEditor.getTimeZones().forEach(timeZoneRequest -> {
            TimeZoneBean timeZoneBean = timeZoneRepository.findById(timeZoneRequest.getId()).orElse(null);
            if (timeZoneBean == null){
               timeZoneBean = new TimeZoneBean();
               timeZoneBean.setId(timeZoneRequest.getId());
               timeZoneBean.setCountryId(timeZoneRequest.getCountryId());
            }
            timeZoneBean.setZoneName(timeZoneRequest.getZoneName());
            timeZoneBean.setGmtOffset(timeZoneRequest.getGmtOffset());
            timeZoneBean.setGmtOffsetName(timeZoneRequest.getGmtOffsetName());
            timeZoneBean.setAbbreviation(timeZoneRequest.getAbbreviation());
            timeZoneBean.setTzName(timeZoneRequest.getTzName());
            timeZoneBean.setDeleted(timeZoneRequest.isDeleted());

            timeZoneRepository.save(timeZoneBean);
         });

         countryEditor.getStateEditors().forEach(stateEditor -> {
            CountryStateBean countryStateBean = finalCountryBean.getStates().get(stateEditor.getId());
            if(countryStateBean == null){
               countryStateBean = new CountryStateBean();
               countryStateBean.setId(stateEditor.getId());
               countryStateBean.setCountryId(stateEditor.getCountryId());
            }
            countryStateBean.setCode(stateEditor.getCode());
            countryStateBean.setEnabled(stateEditor.isEnabled());

            CountryStateBean finalCountryStateBean = countryStateBean;

            stateEditor.getDescriptions().forEach(stateEditorDesc -> {
               CountryStateDescriptionBean countryStateDescriptionBean = finalCountryStateBean.getDescriptions()
                       .get(stateEditorDesc.getLanguage());
               if(countryStateDescriptionBean == null){
                  countryStateDescriptionBean = new CountryStateDescriptionBean();
                  countryStateDescriptionBean.setId(stateEditorDesc.getId());
                  countryStateDescriptionBean.setStateId(stateEditorDesc.getStateId());
                  countryStateDescriptionBean.setLanguage(stateEditorDesc.getLanguage());
               }
               countryStateDescriptionBean.setName(stateEditorDesc.getName());
               finalCountryStateBean.addDescription(countryStateDescriptionBean);
            });
            countryStateBean = finalCountryStateBean;

            stateEditor.getCityEditors().forEach(cityEditor -> {
               CityBean cityBean = finalCountryStateBean.getCities().get(cityEditor.getId());
               if(cityBean == null){
                  cityBean = new CityBean();
                  cityBean.setId(cityEditor.getId());
                  cityBean.setStateId(cityEditor.getStateId());
               }
               cityBean.setImage(cityEditor.getImage());
               cityBean.setCode(cityEditor.getCode());
               cityBean.setEnabled(cityEditor.isEnabled());

               if(!cityEditor.getImages().isEmpty()){
                  cityEditor.getImages().forEach(cityImage -> {
                     CityImageBean cityImageBean = cityImageRepository
                             .findByCityIdAndId(cityImage.getCityId(), cityImage.getId()).orElse(null);
                     if(cityImageBean == null){
                        cityImageBean = new CityImageBean();
                        cityImageBean.setId(cityImage.getId());
                        cityImageBean.setCityId(cityImage.getCityId());
                     }
                     cityImageBean.setClientId(cityImage.getClientId());
                     cityImageBean.setOriginalName(cityImage.getOriginalName());
                     cityImageBean.setExtension(cityImage.getExtension());
                     cityImageBean.setMimeType(cityImage.getMimeType());
                     cityImageBean.setDeleted(cityImage.isDeleted());
                     cityImageRepository.save(cityImageBean);
                  });
               }

               CityBean finalCityBean = cityBean;

               cityEditor.getDescriptions().forEach(cityEditorDesc -> {
                  CityDescriptionBean cityDescriptionBean = finalCityBean.getDescriptions().get(cityEditorDesc.getLanguage());
                  if(cityDescriptionBean == null){
                     cityDescriptionBean = new CityDescriptionBean();
                     cityDescriptionBean.setId(cityEditorDesc.getId());
                     cityDescriptionBean.setCityId(cityEditorDesc.getCityId());
                     cityDescriptionBean.setLanguage(cityEditorDesc.getLanguage());
                  }
                  cityDescriptionBean.setName(cityEditorDesc.getName());
                  finalCityBean.addDescription(cityDescriptionBean);
               });
               cityBean = finalCityBean;
               finalCountryStateBean.addCity(cityBean);
            });
            countryStateBean = finalCountryStateBean;
            finalCountryBean.addState(countryStateBean);
         });
         countryBean = finalCountryBean;
         countryRepository.save(countryBean);
      });
   }
}
