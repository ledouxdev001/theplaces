package com.hogo.places.srvc.core.configuration.banner;

import java.util.List;

public interface BannerService {
   void save(List<AddBannerRequest> bannerRequests);

   List<BannerBean> findAll();
}
