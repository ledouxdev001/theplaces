package com.hogo.places.srvc.controller.social;

import com.hogo.places.srvc.core.configuration.social.SocialMediaType;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

public class SocialMediaRequest {
   private SocialMediaType type;

   @NotEmpty(message = "Icon is required")
   @Pattern(regexp = "^fab\\sfa-[a-z]+$", flags = Pattern.Flag.CANON_EQ, message = "example: fab fa-xxxxxxx")
   private String icon;
   private boolean visible;

   public SocialMediaType getType() {
      return type;
   }

   public void setType(SocialMediaType type) {
      this.type = type;
   }

   public String getIcon() {
      return icon;
   }

   public boolean isVisible() {
      return visible;
   }

   public void setVisible(boolean visible) {
      this.visible = visible;
   }

   public void setIcon(String icon) {
      this.icon = icon;
   }
}
