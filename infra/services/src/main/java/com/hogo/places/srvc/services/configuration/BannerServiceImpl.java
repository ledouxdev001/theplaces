package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.banner.AddBannerImageRequest;
import com.hogo.places.srvc.core.configuration.banner.AddBannerRequest;
import com.hogo.places.srvc.core.configuration.banner.BannerBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BannerServiceImpl implements BannerService {

   private final BannerRepository bannerRepository;
   private final BannerImageRepository bannerImageRepository;

   public BannerServiceImpl(BannerRepository bannerRepository, BannerImageRepository bannerImageRepository) {
      this.bannerRepository = bannerRepository;
      this.bannerImageRepository = bannerImageRepository;
   }

   @Transactional
   @Override
   public void save(List<AddBannerRequest> bannerRequests) {
      bannerRequests.forEach(addBannerRequest -> {
         BannerBean bannerBean = bannerRepository.findById(addBannerRequest.getId()).orElse(null);
         if (bannerBean == null) {
            bannerBean = new BannerBean();
            bannerBean.setId(addBannerRequest.getId());
         }
         bannerBean.setName(addBannerRequest.getName());
         bannerBean.setType(addBannerRequest.getType());
         bannerBean.setSection(addBannerRequest.getSection());
         bannerBean.setDisplayOrder(addBannerRequest.getDisplayOrder());
         bannerBean.setEnabled(addBannerRequest.isEnabled());
         bannerBean.setDeleted(addBannerRequest.isDeleted());
         bannerBean = bannerRepository.saveAndFlush(bannerBean);
         for (AddBannerImageRequest addBannerImageRequest : addBannerRequest.getImages()){
            BannerImageBean bannerImageBean = bannerImageRepository.findByBannerIdAndId(bannerBean.getId(), addBannerImageRequest.getId()).orElse(null);
            if(bannerImageBean == null){
               bannerImageBean = new BannerImageBean();
               bannerImageBean.setId(addBannerImageRequest.getId());
            }
            bannerImageBean.setBannerId(bannerBean.getId());
            bannerImageBean.setClientId(addBannerImageRequest.getClientId());
            bannerImageBean.setOriginalName(addBannerImageRequest.getOriginalName());
            bannerImageBean.setExtension(addBannerImageRequest.getExtension());
            bannerImageBean.setMimeType(addBannerImageRequest.getMimeType());
            bannerImageBean.setEnabled(addBannerImageRequest.isEnabled());
            bannerImageBean.setDefaultImage(addBannerImageRequest.isDefaultImage());
            bannerImageBean.setDeleted(addBannerImageRequest.isDeleted());
            bannerBean.addImage(bannerImageBean);
         }
         bannerRepository.save(bannerBean);
      });
   }

   @Override
   public List<BannerBean> findAll() {
      return bannerRepository.findByEnabledIsTrueAndDeletedIsFalse();
   }
}