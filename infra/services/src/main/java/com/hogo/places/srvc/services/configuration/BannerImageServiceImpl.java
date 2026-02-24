package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.banner.BannerImageBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerImageService;
import com.hogo.places.srvc.core.configuration.banner.BannerRepository;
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
public class BannerImageServiceImpl implements BannerImageService{

   public static final String BANNER_FILES_ROOT_PATH = "banners.files.root-path";

   private final SystemPropertyRepository systemPropertyRepository;
   private final BannerImageRepository bannerImageRepository;
   private final BannerRepository bannerRepository;
   private final FileService fileService;

   public BannerImageServiceImpl(SystemPropertyRepository systemPropertyRepository,
                                 BannerImageRepository bannerImageRepository,
                                 BannerRepository bannerRepository, FileService fileService) {
      this.systemPropertyRepository = systemPropertyRepository;
      this.bannerImageRepository = bannerImageRepository;
      this.bannerRepository = bannerRepository;
      this.fileService = fileService;
   }

   @Override
   public BannerImageBean findDefaultImage(Long bannerId) {
      return bannerImageRepository.findByBannerIdAndDefaultImageIsTrueAndDeletedIsFalse(bannerId).orElse(null);
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long bannerId, String filename, String mimeType) {
      Resource resource;
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(BANNER_FILES_ROOT_PATH);
      if (optional.isEmpty()) {
         throw new ImageServiceException("property '" + BANNER_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      resource = fileService.getResource(domainRoot, bannerId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource getDefaultBannerImage() {
      String filename = "banner1.jpg";
      Resource resource = new ClassPathResource("static/images/banner1.jpg");

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType("image/jpg")
              .build();
   }

   @Override
   public Optional<BannerImageBean> findByBannerIdAndId(Long bannerId, Long imageId) {
      return bannerImageRepository.findByBannerIdAndId(bannerId, imageId);
   }
}
