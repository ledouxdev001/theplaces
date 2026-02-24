package com.hogo.places.srvc.controller.customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CustomerDto {
   private Long id;
   private String name;
   private Integer displayOrder;
   private String logo;
   private boolean enabled;
}
