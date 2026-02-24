package com.hogo.places.srvc.controller.banner;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BannerImageRequest {
   private Long id;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   private String clientId;
   @NotEmpty
   @Pattern(regexp = "^[^\\/\\\\]+(\\.(png|jpe?g))$", flags = Pattern.Flag.CANON_EQ, message = "Only JPEG, PNG or JPG images are allowed")
   private String originalName;
   @NotEmpty
   @Pattern(regexp = "^(jpe?g|png)$", flags = Pattern.Flag.CANON_EQ, message = "Only JPEG, PNG or JPG images are allowed")
   private String extension;
   @NotEmpty
   @Pattern(regexp = "^(image/(jpe?g|png))$", flags = Pattern.Flag.CANON_EQ, message = "Only JPEG, PNG or JPG images are allowed")
   private String mimeType;
   private boolean enabled;
   private boolean defaultImage;
   private boolean deleted;
}
