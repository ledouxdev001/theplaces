package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.configuration.category.image.CategoryImageBean;
import com.hogo.places.srvc.core.configuration.category.image.CategoryImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCategoryImageRepository extends JpaRepository<CategoryImageBean, Long>, CategoryImageRepository {
}
