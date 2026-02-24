package com.hogo.places.srvc.core.configuration.banner;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBannerRequest {
   private Long id;
   private BannerType type;
   private BannerSection section;
   private String name;
   private Integer displayOrder;
   private boolean enabled;
   private List<AddBannerImageRequest> images;
   private boolean deleted;
}
