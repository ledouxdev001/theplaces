package com.hogo.places.srvc.core.system.country;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "city_images")
@Table(name = "city_images")
public class CityImageBean {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;
   @Column(name = "city_id", nullable=false)
   private Long cityId;

   @Column(name = "client_id")
   private String clientId;

   @Column(name = "original_name")
   private String originalName;

   private String extension;

   @Column(name = "mime_type")
   private String mimeType;

   private boolean deleted;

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

   public String getClientId() {
      return clientId;
   }

   public void setClientId(String clientId) {
      this.clientId = clientId;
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

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }
}
