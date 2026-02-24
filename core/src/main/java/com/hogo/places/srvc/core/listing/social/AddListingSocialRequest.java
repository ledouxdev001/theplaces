package com.hogo.places.srvc.core.listing.social;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddListingSocialRequest {
   private String mediaId;
   private String url;
}
