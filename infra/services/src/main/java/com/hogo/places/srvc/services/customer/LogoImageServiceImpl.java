package com.hogo.places.srvc.services.customer;

import com.hogo.places.srvc.core.customer.LogoImageBean;
import com.hogo.places.srvc.core.customer.LogoImageRepository;
import com.hogo.places.srvc.core.customer.LogoImageService;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class LogoImageServiceImpl implements LogoImageService {

   public static final String LOGO_CUSTOMER_IMAGE_FILES_ROOT_PATH = "customers.files.root-path";
   private final LogoImageRepository logoImageRepository;
   private final SystemPropertyRepository systemPropertyRepository;
   private final FileService fileService;

   public LogoImageServiceImpl(LogoImageRepository logoImageRepository,
                               SystemPropertyRepository systemPropertyRepository, FileService fileService) {
      this.logoImageRepository = logoImageRepository;
      this.systemPropertyRepository = systemPropertyRepository;
      this.fileService = fileService;
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long customerId, String filename, String mimeType) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(LOGO_CUSTOMER_IMAGE_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + LOGO_CUSTOMER_IMAGE_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      Resource resource = fileService.getResource(domainRoot, customerId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource getDefaultLogoImage() {
      String filename = "cl4.png";
      Resource resource = new ClassPathResource("static/images/cl4.png");

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType("image/png")
              .build();
   }

   @Override
   public Optional<LogoImageBean> findByCustomerIdAndId(Long customerId, Long imageId) {
      return logoImageRepository.findByCustomerIdAndId(customerId, imageId);
   }
}
