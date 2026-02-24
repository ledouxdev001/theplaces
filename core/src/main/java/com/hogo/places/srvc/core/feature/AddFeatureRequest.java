package com.hogo.places.srvc.core.feature;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddFeatureRequest {
   private String id;
   private String icon;
   private String code;
   private boolean visible;
   private List<AddFeatureDescriptionRequest> descriptions;

   public String getId() {
      return id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getIcon() {
      return icon;
   }

   public void setIcon(String icon) {
      this.icon = icon;
   }

   public String getCode() {
      return code;
   }

   public void setCode(String code) {
      this.code = code;
   }

   public boolean isVisible() {
      return visible;
   }

   public void setVisible(boolean visible) {
      this.visible = visible;
   }

   public List<AddFeatureDescriptionRequest> getDescriptions() {
      return descriptions;
   }

   public void setDescriptions(List<AddFeatureDescriptionRequest> descriptions) {
      this.descriptions = descriptions;
   }
}
