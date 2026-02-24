package com.hogo.places.srvc.core.configuration.category.image;

import com.hogo.places.srvc.core.image.ImageResource;

import java.io.InputStream;
import java.util.Optional;

public interface CategoryImageService {
   Optional<CategoryImageBean> findCategoryImage(Long categoryId, Long imageId);
   void store(Long categoryId, InputStream inputStream, String filename);
   ImageResource get(Long categoryId, String filename, String mimeType);
   ImageResource getDefaultCategoryImage();
   CategoryImageBean getCategoryImage(Long categoryId);
}
