package com.hogo.places.srvc.controller.assembler;

import com.hogo.places.srvc.controller.configuration.CategoryDto;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ConfigurationMapper {

   ConfigurationMapper INSTANCE = Mappers.getMapper(ConfigurationMapper.class);

   CategoryDto toDto(CategoryBean categoryBean);
}
