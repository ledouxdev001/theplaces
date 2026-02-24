package com.hogo.places.srvc.controller.customer;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
public class CustomerImageRequest {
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
   private boolean deleted;
}
