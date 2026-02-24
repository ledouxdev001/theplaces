package com.hogo.places.srvc.controller.configuration;

import com.hogo.places.srvc.controller.configuration.banner.BannerResponse;
import com.hogo.places.srvc.controller.configuration.country.CountryDto;
import com.hogo.places.srvc.controller.configuration.country.CurrencyDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetConfigurationResponse {
   private List<CountryDto> countries;
   private List<CategoryDto> categories;
   private List<FeatureDto> features;
   private List<SocialMediaDto> socials;
   private List<SupportedLanguageDto> languages;
   private List<CurrencyDto> currencies;
   private List<BannerResponse> banners;
}
