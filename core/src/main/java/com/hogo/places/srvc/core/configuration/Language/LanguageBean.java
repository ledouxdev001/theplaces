package com.hogo.places.srvc.core.configuration.Language;

import com.hogo.places.srvc.core.Language;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Table(name = "languages")
@Entity(name = "languages")
public class LanguageBean implements Serializable {
   private static final long serialVersionUID = 1L;
   @Id
   private String id;
   private String name;
   @Enumerated(EnumType.STRING)
   private Language code;
   private boolean enabled;

   public String getId() {
      return id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Language getCode() {
      return code;
   }

   public void setCode(Language code) {
      this.code = code;
   }

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }
}
