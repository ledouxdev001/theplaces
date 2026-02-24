package com.hogo.places.srvc.core.configuration.banner;

import java.util.List;
import java.util.Optional;

public interface BannerRepository {
   BannerBean save(BannerBean bannerBean);
   Optional<BannerBean> findById(Long id);
   void deleteAll();

   BannerBean saveAndFlush(BannerBean bannerBean);

   List<BannerBean> findAll();

   List<BannerBean> findByEnabledIsTrueAndDeletedIsFalse();
}
