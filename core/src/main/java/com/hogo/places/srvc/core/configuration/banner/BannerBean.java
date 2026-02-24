package com.hogo.places.srvc.core.configuration.banner;

import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "banners")
@Table(name = "banners")
public class BannerBean extends BaseBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;
   @Enumerated(EnumType.STRING)
   private BannerType type;
   @Enumerated(EnumType.STRING)
   private BannerSection section;
   @Column(name = "display_order")
   private Integer displayOrder;
   private String name;
   private boolean enabled;
   private boolean deleted;

   @OneToMany(mappedBy="bannerId", targetEntity= BannerImageBean.class,
           cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name="clientId")
   private Map<String, BannerImageBean> images = new HashMap<>();

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public BannerType getType() {
      return type;
   }

   public void setType(BannerType type) {
      this.type = type;
   }

   public BannerSection getSection() {
      return section;
   }

   public void setSection(BannerSection section) {
      this.section = section;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Integer getDisplayOrder() {
      return displayOrder;
   }

   public void setDisplayOrder(Integer displayOrder) {
      this.displayOrder = displayOrder;
   }

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   public Map<String, BannerImageBean> getImages() {
      return images;
   }

   public void setImages(Map<String, BannerImageBean> images) {
      this.images = images;
   }

   public void addImage(BannerImageBean bannerImageBean){
      images.put(bannerImageBean.getClientId(), bannerImageBean);
   }
}
