package com.hogo.places.srvc.core.listing.image;

import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Entity(name = "listing_images")
@Table(name = "listing_images")
public class ListingImageBean extends BaseBean implements Serializable {
   private static final long serialVersionUID = 1L;
   
   @Id
   @SequenceGenerator(name = "listing_images_id_sequence", sequenceName = "listing_images_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_images_id_sequence")
   private Long id;
   @Column(name = "listing_id", nullable=false)
   private Long listingId;

   @Column(name = "client_id")
   private String clientId;

   @Column(name = "original_name")
   private String originalName;

   @Column(name = "default_image")
   private boolean defaultImage;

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

   public boolean isDefaultImage() {
      return defaultImage;
   }
   public void setDefaultImage(boolean defaultImage) {
      this.defaultImage = defaultImage;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public String getOriginalName() {
      return originalName;
   }
   public void setOriginalName(String originalName) {
      this.originalName = originalName;
   }

   public String getClientId() {
      return clientId;
   }

   public void setClientId(String clientId) {
      this.clientId = clientId;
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

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      ListingImageBean that = (ListingImageBean) o;
      return id == that.id;
   }

   @Override
   public int hashCode() {
      return Objects.hash(id);
   }

   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("ListingImageBean [id=");
      builder.append(id);
      builder.append(", originalName=");
      builder.append(originalName);
      builder.append("]");
      return builder.toString();
   }
}
