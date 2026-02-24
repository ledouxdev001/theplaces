package com.hogo.places.srvc.core.feature;

import com.hogo.places.srvc.core.LightDescription;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "feature_descriptions")
@Table(name = "feature_descriptions")
public class FeatureDescriptionBean extends LightDescription implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @Column(unique=true, nullable=false)
   private Long id;
   @Column(name = "feature_id", nullable = false)
   private String featureId;

   @Override
   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getFeatureId() {
      return featureId;
   }

   public void setFeatureId(String featureId) {
      this.featureId = featureId;
   }
}
