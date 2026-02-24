package com.hogo.places.srvc.core.configuration.banner;

import java.util.List;
import java.util.Optional;

public interface BannerImageRepository {

   Optional<BannerImageBean> findByBannerIdAndId(Long bannerId, Long imageId);

   Optional<BannerImageBean> findByBannerIdAndDefaultImageIsTrueAndDeletedIsFalse(Long bannerId);
   List<BannerImageBean> findAll();

   Optional<BannerImageBean> findById(Long id);

   BannerImageBean save(BannerImageBean bannerImageBean);
}
