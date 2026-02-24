package com.hogo.places.srvc.config;

import com.hogo.places.srvc.core.Language;
import org.springframework.core.convert.converter.Converter;

class StringToLanguageConvertor implements Converter<String, Language> {
   @Override
   public Language convert(String source) {
      return Language.parse(source);
   }
}
