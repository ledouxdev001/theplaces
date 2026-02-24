package com.hogo.places.srvc.core.configuration.social;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "social_medias")
@Table(name = "social_medias")
public class SocialMediaBean implements Serializable {
   private static final long serialVersionUID = 1L;
   
   @Id
   @Column(unique=true, nullable=false)
   private String id;

   @Enumerated(EnumType.STRING)
   private SocialMediaType type;

   private String icon;

   private boolean visible;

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

   public SocialMediaType getType() {
      return type;
   }

   public void setType(SocialMediaType type) {
      this.type = type;
   }
}
