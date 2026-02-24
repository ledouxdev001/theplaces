package com.hogo.places.srvc.controller.banner;

import com.hogo.places.srvc.core.configuration.banner.BannerSection;
import com.hogo.places.srvc.core.configuration.banner.BannerType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BannerRequest {
   private Long id;
   private BannerType type;
   private BannerSection section;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   private String name;
   private Integer displayOrder;
   private boolean enabled;
   private List<BannerImageRequest> images;
   private boolean deleted;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public BannerType getType() {
      return type;
   }

   public void setType(BannerType type) {
      this.type = type;
   }

   public BannerSection getSection() {
      return section;
   }

   public void setSection(BannerSection section) {
      this.section = section;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Integer getDisplayOrder() {
      return displayOrder;
   }

   public void setDisplayOrder(Integer displayOrder) {
      this.displayOrder = displayOrder;
   }

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public List<BannerImageRequest> getImages() {
      return images;
   }

   public void setImages(List<BannerImageRequest> images) {
      this.images = images;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }
}
