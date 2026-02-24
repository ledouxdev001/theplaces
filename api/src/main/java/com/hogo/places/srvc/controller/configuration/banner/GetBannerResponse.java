package com.hogo.places.srvc.controller.configuration.banner;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetBannerResponse {
   List<BannerResponse> banners;
}
