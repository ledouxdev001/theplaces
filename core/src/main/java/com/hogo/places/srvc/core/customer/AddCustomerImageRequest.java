package com.hogo.places.srvc.core.customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddCustomerImageRequest {
   private Long id;
   private String clientId;
   private String originalName;
   private String extension;
   private String mimeType;
   private boolean deleted;
}
