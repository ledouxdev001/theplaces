package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.category.image.CategoryImageBean;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageRepository;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageService;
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

import java.io.InputStream;
import java.util.Optional;

@Service
public class CategoryImageServiceImpl implements CategoryImageService {
   private static final String CATEGORY_FILES_ROOT_PATH = "categories.files.root-path";
   private final CategoryImageRepository categoryImageRepository;
   private final SystemPropertyRepository systemPropertyRepository;
   private final FileService fileService;

   public CategoryImageServiceImpl(CategoryImageRepository categoryImageRepository,
                                   SystemPropertyRepository systemPropertyRepository, FileService fileService) {
      this.categoryImageRepository = categoryImageRepository;
      this.systemPropertyRepository = systemPropertyRepository;
      this.fileService = fileService;
   }

   @Override
   @Transactional(propagation = Propagation.NEVER)
   public void store(Long categoryId, InputStream inputStream, String filename) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(CATEGORY_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + CATEGORY_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      fileService.store(domainRoot, categoryId.toString(), inputStream, filename);
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long categoryId, String filename, String mimeType) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(CATEGORY_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + CATEGORY_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      Resource resource = fileService.getResource(domainRoot, categoryId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource getDefaultCategoryImage() {
      String filename = "cat4.jpg";
      Resource resource = new ClassPathResource("static/images/cat4.jpg");

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType("image/jpg")
              .build();
   }

   @Override
   public Optional<CategoryImageBean> findCategoryImage(Long categoryId, Long imageId) {
      return categoryImageRepository.findByCategoryIdAndId(categoryId, imageId);
   }

   @Override
   public CategoryImageBean getCategoryImage(Long categoryId) {
      return categoryImageRepository.findByCategoryIdAndDeletedIsFalse(categoryId).orElse(null);
   }
}
