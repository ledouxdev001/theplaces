package com.hogo.places.srvc.core.configuration.category.image;
import java.util.Optional;

public interface CategoryImageRepository {
   CategoryImageBean save(CategoryImageBean categoryImageBean);
   Optional<CategoryImageBean> findById(Long id);
   Optional<CategoryImageBean> findByClientId(String clientId);
   Optional<CategoryImageBean> findByCategoryIdAndDeletedIsFalse(Long categoryId);
   Optional<CategoryImageBean> findByCategoryIdAndId(Long categoryId, Long imageId);
   void deleteAllInBatch();
}
