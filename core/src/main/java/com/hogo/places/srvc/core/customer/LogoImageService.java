package com.hogo.places.srvc.core.customer;

import com.hogo.places.srvc.core.image.ImageResource;

import java.util.Optional;

public interface LogoImageService {
   ImageResource get(Long customerId, String filename, String mimeType);
   ImageResource getDefaultLogoImage();

   Optional<LogoImageBean> findByCustomerIdAndId(Long customerId, Long imageId);
}
