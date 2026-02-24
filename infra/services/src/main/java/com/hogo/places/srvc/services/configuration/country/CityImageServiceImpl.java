package com.hogo.places.srvc.services.configuration.country;

import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import com.hogo.places.srvc.core.system.country.CityImageBean;
import com.hogo.places.srvc.core.system.country.CityImageRepository;
import com.hogo.places.srvc.core.system.country.CityImageService;
import com.hogo.places.srvc.core.system.country.CityRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CityImageServiceImpl implements CityImageService {

   public static final String CITY_FILES_ROOT_PATH = "cities.files.root-path";

   private final SystemPropertyRepository systemPropertyRepository;
   private final CityImageRepository cityImageRepository;
   private final CityRepository cityRepository;
   private final FileService fileService;

   public CityImageServiceImpl(SystemPropertyRepository systemPropertyRepository,
                               CityImageRepository cityImageRepository, CityRepository cityRepository,
                               FileService fileService) {
      this.systemPropertyRepository = systemPropertyRepository;
      this.cityImageRepository = cityImageRepository;
      this.cityRepository = cityRepository;
      this.fileService = fileService;
   }


   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long cityId, String filename, String mimeType) {
      Resource resource;
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(CITY_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + CITY_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      resource = fileService.getResource(domainRoot, cityId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource getDefaultCityImage() {
      String filename = "banner1.jpg";
      Resource resource = new ClassPathResource("static/images/banner1.jpg");

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType("image/jpg")
              .build();
   }

   @Override
   public Optional<CityImageBean> findByCityIdAndId(Long cityId, Long imageId) {
      return cityImageRepository.findByCityIdAndId(cityId, imageId);
   }

   @Override
   public Optional<CityImageBean> findByCityImage(Long cityId) {
      return cityImageRepository.findByCityIdAndDeletedIsFalse(cityId);
   }
}
