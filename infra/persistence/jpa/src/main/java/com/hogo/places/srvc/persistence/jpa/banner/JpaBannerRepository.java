package com.hogo.places.srvc.persistence.jpa.banner;

import com.hogo.places.srvc.core.configuration.banner.BannerBean;
import com.hogo.places.srvc.core.configuration.banner.BannerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaBannerRepository extends JpaRepository<BannerBean, Long>, BannerRepository {
}
