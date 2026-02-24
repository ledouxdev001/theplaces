package com.hogo.places.srvc.core.feature;


import com.hogo.places.srvc.core.Language;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "features")
@Table(name = "features")
public class FeatureBean implements Serializable, Comparable<FeatureBean> {
   private static final long serialVersionUID = 1L;
   
   @Id
   @Column(unique=true, nullable=false)
   private String id;
   private String icon;
   private String code;
   private boolean visible;
   private boolean deleted;

   @OneToMany(mappedBy="featureId", targetEntity = FeatureDescriptionBean.class,
           cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
   @MapKey(name="language")
   private Map<Language, FeatureDescriptionBean> descriptions = new HashMap<>();

   public String getId() {
      return id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public boolean isVisible() {
      return visible;
   }

   public void setVisible(boolean visible) {
      this.visible = visible;
   }

   public String getIcon() {
      return icon;
   }

   public void setIcon(String icon) {
      this.icon = icon;
   }
   public String getCode() {
      return code;
   }

   public void setCode(String code) {
      this.code = code;
   }


   public void addDescription(FeatureDescriptionBean featureDescriptionBean){
      descriptions.put(featureDescriptionBean.getLanguage(), featureDescriptionBean);
   }

   public Map<Language, FeatureDescriptionBean> getDescriptions() {
      return descriptions;
   }

   public void setDescriptions(Map<Language, FeatureDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   @Override
   public int compareTo(FeatureBean o) {
      return 0;
   }
}
