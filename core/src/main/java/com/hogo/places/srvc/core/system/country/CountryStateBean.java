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

@Entity(name = "states")
@Table(name = "states")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CountryStateBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @Column(unique=true, nullable=false)
   private Long id;

   @Column(name = "country_id")
   private String countryId;
   private String code;
   private boolean enabled;

   @OneToMany(mappedBy="stateId", fetch = FetchType.EAGER,
           targetEntity= CityBean.class, cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name = "id")
   private Map<Long, CityBean> cities = new HashMap<>();

   @OneToMany(mappedBy="stateId", fetch = FetchType.EAGER, targetEntity = CountryStateDescriptionBean.class,
         cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name="language")
   private Map<Language, CountryStateDescriptionBean> descriptions = new HashMap<>();
   
   public Long getId() {
      return id;
   }
   public void setId(Long id) {
      this.id = id;
   }
   public String getCountryId() {
      return countryId;
   }
   public void setCountryId(String countryId) {
      this.countryId = countryId;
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
   public Map<Long, CityBean> getCities() {
      if(cities == null) {
         cities = new HashMap<>();
      }
      return Collections.unmodifiableMap(cities);
   }
   public void setCities(Map<Long, CityBean> cities) {
      this.cities = cities;
   }
   public void addCity(CityBean city) {
      cities.put(city.getId(), city);
   }

   public void addDescription(CountryStateDescriptionBean description) {
      descriptions.put(description.getLanguage(), description);
   }
   
   public Map<Language, CountryStateDescriptionBean> getDescriptions() {
      return (Collections.unmodifiableMap(descriptions));
   }

   public void setDescriptions(Map<Language, CountryStateDescriptionBean> descriptions) {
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
      CountryStateBean other = (CountryStateBean)obj;
      if(id == null) {
         if(other.id != null)
            return false;
      } else if(!id.equals(other.id))
         return false;
      return true;
   }
   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("CountryStateBean [id=");
      builder.append(id);
      builder.append(", code=");
      builder.append(code);
      builder.append("]");
      return builder.toString();
   }
}
