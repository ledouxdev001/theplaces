package com.hogo.places.srvc.persistence.jpa.configuration;

import com.hogo.places.srvc.core.configuration.category.CategoryBean;
import com.hogo.places.srvc.core.configuration.category.CategoryRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaCategoryRepository extends JpaRepository<CategoryBean, Long>, CategoryRepository {

    @Query("SELECT c FROM categories c WHERE c.deleted = false")
    List<CategoryBean> findAvailable();

}
