package com.hogo.places.srvc.core.configuration.banner;

import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "banner_images")
@Table(name = "banner_images")
public class BannerImageBean extends BaseBean implements Serializable {
   private static final long serialVersionIUD = 1L;

   @Id
   private Long id;
   @Column(name = "client_id", unique = true)
   private String clientId;
   @Column(name = "banner_id")
   private Long bannerId;
   @Column(name = "original_name")
   private String originalName;
   private String extension;
   @Column(name = "mime_type")
   private String mimeType;
   private boolean enabled;
   private boolean deleted;
   @Column(name = "default_image")
   private boolean defaultImage;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getClientId() {
      return clientId;
   }

   public void setClientId(String clientId) {
      this.clientId = clientId;
   }

   public Long getBannerId() {
      return bannerId;
   }

   public void setBannerId(Long bannerId) {
      this.bannerId = bannerId;
   }

   public String getOriginalName() {
      return originalName;
   }

   public void setOriginalName(String originalName) {
      this.originalName = originalName;
   }

   public String getExtension() {
      return extension;
   }

   public void setExtension(String extension) {
      this.extension = extension;
   }

   public String getMimeType() {
      return mimeType;
   }

   public void setMimeType(String mimeType) {
      this.mimeType = mimeType;
   }

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   public boolean isDefaultImage() {
      return defaultImage;
   }

   public void setDefaultImage(boolean defaultImage) {
      this.defaultImage = defaultImage;
   }
}
