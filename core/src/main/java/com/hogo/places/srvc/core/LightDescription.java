package com.hogo.places.srvc.core;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.util.Objects;

@MappedSuperclass
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class LightDescription implements Serializable {
   private static final long serialVersionUID = 1L;
   @Enumerated(EnumType.STRING)
   private Language language;
   private String name;
   private String description;
   public abstract Long getId();

   public Language getLanguage() {
      return this.language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }
   public String getDescription() {
      return description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   @Override
   public int hashCode() {
      return Objects.hash(getId());
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      LightDescription that = (LightDescription) o;
      return getId() == that.getId();
   }

   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("Description [id=");
      builder.append(getId());
      builder.append(", language=");
      builder.append(language);
      builder.append(", name=");
      builder.append(name);
      builder.append("]");
      return builder.toString();
   }
}
