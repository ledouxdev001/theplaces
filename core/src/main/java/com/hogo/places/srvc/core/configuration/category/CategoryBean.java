package com.hogo.places.srvc.core.configuration.category;


import com.hogo.places.srvc.core.Language;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "categories")
@Table(name = "categories")
public class CategoryBean implements Serializable, Comparable<CategoryBean> {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "categories_id_sequence", sequenceName = "categories_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categories_id_sequence")
   @Column(unique=true, nullable=false)
   private Long id;
   private String icon;
   private String image;
   private boolean visible;
   private String code;
   @Column(name = "parent_id")
   private Long parentId;
   private boolean deleted;
   @Column(name = "display_on_home_page")
   private  boolean displayOnHomePage;
   @Column(name = "home_page_color")
   private String homePageColor;

   @OneToMany(mappedBy="categoryId", targetEntity=CategoryDescriptionBean.class,
              cascade ={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}, fetch = FetchType.LAZY)
   @MapKey(name="language")
   private Map<Language, CategoryDescriptionBean> descriptions = new HashMap<>();

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getIcon() {
      return icon;
   }

   public void setIcon(String icon) {
      this.icon = icon;
   }

   public boolean isVisible() {
      return visible;
   }

   public void setVisible(boolean visible) {
      this.visible = visible;
   }

   public String getCode() {
      return code;
   }

   public void setCode(String code) {
      this.code = code;
   }
   public Long getParentId() {
      return parentId;
   }
   public void setParentId(Long parentId) {
      this.parentId = parentId;
   }

   public String getHomePageColor() {
      return homePageColor;
   }

   public void setHomePageColor(String homePageColor) {
      this.homePageColor = homePageColor;
   }

   public String getImage() {
      return image;
   }

   public void setImage(String image) {
      this.image = image;
   }

   public boolean isDisplayOnHomePage() {
      return displayOnHomePage;
   }

   public void setDisplayOnHomePage(boolean displayOnHomePage) {
      this.displayOnHomePage = displayOnHomePage;
   }

   public void addDescription(CategoryDescriptionBean description) {
      descriptions.put(description.getLanguage(), description);
   }

   public Map<Language, CategoryDescriptionBean> getDescriptions() {
      return Collections.unmodifiableMap(descriptions);
   }

   public void setDescriptions(Map<Language, CategoryDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   @Override
   public int compareTo(CategoryBean o) {
      return 0;
   }
}
