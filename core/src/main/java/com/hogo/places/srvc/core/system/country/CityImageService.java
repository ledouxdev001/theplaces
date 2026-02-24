package com.hogo.places.srvc.core.system.country;
import com.hogo.places.srvc.core.image.ImageResource;

import java.util.Optional;

public interface CityImageService {
   ImageResource get(Long cityId, String filename, String mimeType);
   ImageResource getDefaultCityImage();
   Optional<CityImageBean> findByCityIdAndId(Long cityId, Long imageId);
   Optional<CityImageBean> findByCityImage(Long cityId);

}
