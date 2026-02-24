package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "cities")
@Table(name = "cities")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CityBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @Column(unique=true, nullable=false)
   private Long id;

   @Column(name = "state_id")
   private Long stateId;
   private String code;
   private boolean enabled;

   private String image;
   @OneToMany(mappedBy="cityId", fetch = FetchType.EAGER, targetEntity=CityDescriptionBean.class,
         cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name="language")
   private Map<Language, CityDescriptionBean> descriptions = new HashMap<>();
   
   public Long getId() {
      return id;
   }
   public void setId(Long id) {
      this.id = id;
   }
   public Long getStateId() {
      return stateId;
   }
   public void setStateId(Long stateId) {
      this.stateId = stateId;
   }
   public String getCode() {
      return code;
   }
   public void setCode(String code) {
      this.code = code;
   }
   public boolean isEnabled() {
      return enabled;
   }
   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public String getImage() {
      return image;
   }

   public void setImage(String image) {
      this.image = image;
   }

   public void addDescription(CityDescriptionBean description) {
      descriptions.put(description.getLanguage(), description);
   }
   public Map<Language, CityDescriptionBean> getDescriptions() {
      return Collections.unmodifiableMap(descriptions);
   }
   public void setDescriptions(Map<Language, CityDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }
   
   @Override
   public int hashCode() {
      final int prime = 31;
      int result = 1;
      result = prime * result + ((id == null) ? 0 : id.hashCode());
      return result;
   }
   @Override
   public boolean equals(Object obj) {
      if(this == obj)
         return true;
      if(obj == null)
         return false;
      if(getClass() != obj.getClass())
         return false;
      CityBean other = (CityBean)obj;
      if(id == null) {
         if(other.id != null)
            return false;
      } else if(!id.equals(other.id))
         return false;
      return true;
   }
}
