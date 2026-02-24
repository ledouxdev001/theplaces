package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.category.AddCategoryRequest;
import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryDescriptionBean;
import com.hogo.places.srvc.core.configuration.category.CategoryRepository;
import com.hogo.places.srvc.core.configuration.category.CategoryService;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageBean;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
@Service
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;
    private CategoryImageRepository categoryImageRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryImageRepository categoryImageRepository) {
        this.categoryRepository = categoryRepository;
        this.categoryImageRepository = categoryImageRepository;
    }

    @Override
    public List<CategoryBean> findAvailable() {
        return categoryRepository.findAvailable();
    }

    @Override
    public Optional<CategoryBean> findCategory(Long categoryId){
        return categoryRepository.findById(categoryId);
    }

    @Override
    public CategoryBean findCategoryByCode(String categoryCode) {
        return categoryRepository.findByCode(categoryCode).orElse(null);
    }

    @Override
    @Transactional
    public void updateCategoriesData(List<AddCategoryRequest> addCategoryRequest) {
        categoryImageRepository.deleteAllInBatch();
        addCategoryRequest.forEach(category -> {
            CategoryBean categoryBean = categoryRepository.findById(category.getId()).orElse(null);
            if(categoryBean == null){
                categoryBean = new CategoryBean();
                categoryBean.setId(category.getId());
            }
            categoryBean.setCode(category.getCode());
            categoryBean.setIcon(category.getIcon());
            categoryBean.setImage(category.getImage());
            categoryBean.setDisplayOnHomePage(category.isDisplayOnHomePage());
            categoryBean.setParentId(category.getParentId());
            categoryBean.setHomePageColor(category.getHomePageColor());
            categoryBean.setVisible(category.isVisible());

            categoryBean = categoryRepository.saveAndFlush(categoryBean);

            if(!category.getAddCategoryImageRequest().isEmpty()) {
                category.getAddCategoryImageRequest().forEach(image -> {
                    CategoryImageBean categoryImageBean = categoryImageRepository
                            .findByCategoryIdAndId(image.getCategoryId(), image.getId()).orElse(null);
                    if(categoryImageBean == null){
                        categoryImageBean = new CategoryImageBean();
                        categoryImageBean.setId(image.getId());
                        categoryImageBean.setCategoryId(image.getCategoryId());
                    }
                    categoryImageBean.setClientId(image.getClientId());
                    categoryImageBean.setExtension(image.getExtension());
                    categoryImageBean.setOriginalName(image.getOriginalName());
                    categoryImageBean.setMimeType(image.getMimeType());
                    categoryImageBean.setDeleted(image.isDeleted());
                    categoryImageRepository.save(categoryImageBean);
                });
            }

            CategoryBean finalCategoryBean = categoryBean;
            category.getDescriptions().forEach(addDesc -> {
                CategoryDescriptionBean categoryDescriptionBean = finalCategoryBean.getDescriptions()
                        .get(addDesc.getLanguage());
                if(categoryDescriptionBean == null){
                    categoryDescriptionBean = new CategoryDescriptionBean();
                    categoryDescriptionBean.setId(addDesc.getId());
                    categoryDescriptionBean.setCategoryId(addDesc.getCategoryId());
                }
                categoryDescriptionBean.setName(addDesc.getName());
                categoryDescriptionBean.setLanguage(addDesc.getLanguage());
                finalCategoryBean.addDescription(categoryDescriptionBean);
            });

            categoryBean = finalCategoryBean;
            categoryRepository.save(categoryBean);
        });
    }
}
