package com.hogo.places.srvc.core.configuration.category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
   List<CategoryBean> findAvailable();
   Optional<CategoryBean> findById(Long id);
   Optional<CategoryBean> findByCode(String categoryCode);
   CategoryBean saveAndFlush(CategoryBean categoryBean);
   CategoryBean save(CategoryBean categoryBean);
}
