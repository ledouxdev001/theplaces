package com.hogo.places.srvc.controller.customer;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
public class CustomerRequest {
   private Long id;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z\\s']+$", flags = Pattern.Flag.CANON_EQ, message = "Not a valid name.")
   private String name;
   private Integer displayOrder;
   @NotEmpty
   @Pattern(regexp = "^[0-9]+(\\.(png|jpe?g))$", flags = Pattern.Flag.CANON_EQ, message = "Only JPEG, PNG or JPG images are allowed")
   private String logo;
   private boolean enabled;
   private CustomerImageRequest customerImageRequest;
}
