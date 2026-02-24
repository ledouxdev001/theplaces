package com.hogo.places.srvc.core.configuration.category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<CategoryBean> findAvailable();
    Optional<CategoryBean> findCategory(Long categoryId);
    CategoryBean findCategoryByCode(String categoryCode);
    void updateCategoriesData(List<AddCategoryRequest> addCategoryRequest);
}
