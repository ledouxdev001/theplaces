package com.hogo.places.srvc.core.configuration.banner;

import com.hogo.places.srvc.core.image.ImageResource;

import java.util.Optional;

public interface BannerImageService {
   BannerImageBean findDefaultImage(Long bannerId);
   ImageResource get(Long bannerId, String filename, String mimeType);
   ImageResource getDefaultBannerImage();
   Optional<BannerImageBean> findByBannerIdAndId(Long bannerId, Long imageId);
}
