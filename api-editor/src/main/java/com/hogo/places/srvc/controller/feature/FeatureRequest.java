package com.hogo.places.srvc.controller.feature;

import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;

public class FeatureRequest {

   @NotEmpty
   @Pattern(regexp = "^([a-z]+)(_[a-z]+)*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphabetic")
   @Length(min = 1, max = 25, message = "Length should be between 1 and 25")
   private String id;
   @NotEmpty
   @Pattern(regexp = "^(la\\sla-([a-z]+-)?[a-z]+)?$", flags = Pattern.Flag.CANON_EQ, message = "Not a valid icon.")
   private String icon;
   @NotEmpty
   @Pattern(regexp = "^([a-z]+)(_[a-z]+)*$", flags = Pattern.Flag.CANON_EQ, message = "Not a valid code.")
   private String code;
   private boolean visible;
   private List<FeatureDescriptionRequest> descriptions;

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

   public List<FeatureDescriptionRequest> getDescriptions() {
      return descriptions;
   }

   public void setDescriptions(List<FeatureDescriptionRequest> descriptions) {
      this.descriptions = descriptions;
   }
}
