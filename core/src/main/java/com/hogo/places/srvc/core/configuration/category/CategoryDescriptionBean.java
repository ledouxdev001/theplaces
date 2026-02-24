package com.hogo.places.srvc.core.configuration.category;

import com.hogo.places.srvc.core.LightDescription;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "category_descriptions")
@Table(name = "category_descriptions")
public class CategoryDescriptionBean extends LightDescription {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;

   @Column(name = "category_id")
   private Long categoryId;

   @Override
   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getCategoryId() {
      return categoryId;
   }
   public void setCategoryId(Long categoryId) {
      this.categoryId = categoryId;
   }
}
