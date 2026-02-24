package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.LightDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "state_descriptions")
@Table(name = "state_descriptions")
public class CountryStateDescriptionBean extends LightDescription implements Comparable<CountryStateDescriptionBean> {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;

   @Column(name = "state_id")
   private Long stateId;

   @Override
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

   @Override
   public int compareTo(CountryStateDescriptionBean o) {
      return getName().compareTo(o.getName());
   }
}
