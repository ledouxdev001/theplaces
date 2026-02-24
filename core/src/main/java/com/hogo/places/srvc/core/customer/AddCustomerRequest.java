package com.hogo.places.srvc.core.customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddCustomerRequest {
   private Long id;
   private String name;
   private Integer displayOrder;
   private String logo;
   private Boolean enabled;
   private AddCustomerImageRequest addCustomerImageRequest;
}
