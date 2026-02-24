package com.hogo.places.srvc.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;

public class JacksonConfig {
   public static final String TIMESTAMP_FORMAT = "yyyy-MM-dd HH:mm:ss.SSS";
   public static final int SIZE = 2;
   public static final int USER_LISTING_SIZE = 100;
   
   @Bean
   public ObjectMapper objectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
      mapper.enable(SerializationFeature.INDENT_OUTPUT);
      //mapper.enableDefaultTyping(ObjectMapper.DefaultTyping.JAVA_LANG_OBJECT);
      //mapper.configure(SerializationFeature.WRITE_NULL_MAP_VALUES, false);

      return mapper;
   }

}
