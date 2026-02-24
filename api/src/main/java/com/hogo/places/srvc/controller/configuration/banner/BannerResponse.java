package com.hogo.places.srvc.controller.configuration.banner;

import com.hogo.places.srvc.core.configuration.banner.BannerSection;
import com.hogo.places.srvc.core.configuration.banner.BannerType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BannerResponse {
   private BannerType type;
   private BannerSection section;
   private List<String> images;
}
