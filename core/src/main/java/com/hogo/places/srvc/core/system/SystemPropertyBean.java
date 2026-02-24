package com.hogo.places.srvc.core.system;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "system_properties")
@Table(name = "system_properties")
public class SystemPropertyBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   private String name;
   private String value;

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getValue() {
      return value;
   }

   public void setValue(String value) {
      this.value = value;
   }
}
