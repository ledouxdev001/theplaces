package com.hogo.places.srvc.config;

import com.hogo.places.srvc.listener.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import java.util.Locale;

@Import({JacksonConfig.class})
@Configuration
public class GeneralConfiguration implements WebMvcConfigurer {
   @Override
   public void addFormatters(FormatterRegistry registry) {
      registry.addConverter(new StringToLanguageConvertor());
   }

   @Bean
   public ApplicationListener applicationListener() {
      return new ApplicationListener();
   }

   @Bean
   public LocaleResolver localeResolver() {
      AcceptHeaderLocaleResolver localResolver = new AcceptHeaderLocaleResolver();
      localResolver.setDefaultLocale(Locale.ENGLISH);
      return localResolver;
   }

   @Override
   public void addInterceptors(InterceptorRegistry interceptorRegistry) {
      interceptorRegistry.addInterceptor(localeChangeInterceptor()).addPathPatterns("/v1/**");
   }

   private LocaleChangeInterceptor localeChangeInterceptor() {
      LocaleChangeInterceptor localeChangeInterceptor = new LocaleChangeInterceptor();
      localeChangeInterceptor.setParamName("language");
      return localeChangeInterceptor;
   }
}
