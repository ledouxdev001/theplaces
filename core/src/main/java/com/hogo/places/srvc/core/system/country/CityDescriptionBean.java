package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.LightDescription;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity(name = "city_descriptions")
@Table(name = "city_descriptions")
public class CityDescriptionBean extends LightDescription implements Comparable<CityDescriptionBean> {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;

   @Column(name = "city_id")
   private Long cityId;

   @Override
   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getCityId() {
      return cityId;
   }
   public void setCityId(Long cityId) {
      this.cityId = cityId;
   }

   @Override
   public int compareTo(CityDescriptionBean o) {
      return getName().compareTo(o.getName());
   }
}
