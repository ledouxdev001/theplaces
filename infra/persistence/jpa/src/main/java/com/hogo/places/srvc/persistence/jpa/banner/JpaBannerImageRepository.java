package com.hogo.places.srvc.persistence.jpa.banner;

import com.hogo.places.srvc.core.configuration.banner.BannerImageBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaBannerImageRepository extends JpaRepository<BannerImageBean, Long>, BannerImageRepository {
}
