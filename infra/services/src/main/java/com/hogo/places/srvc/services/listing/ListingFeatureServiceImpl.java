package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureBean;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureRepository;
import com.hogo.places.srvc.core.listing.feature.ListingFeatureService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

public class ListingFeatureServiceImpl implements ListingFeatureService {
   private ListingFeatureRepository listingFeatureRepository;
   private ListingRepository listingRepository;

   public ListingFeatureServiceImpl(ListingFeatureRepository listingFeatureRepository,
                                    ListingRepository listingRepository) {
      this.listingFeatureRepository = listingFeatureRepository;
      this.listingRepository = listingRepository;
   }

   @Transactional
   @Override
   public void update(Long listingId, Long actingUserId, List<String> featureIds) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
                                       .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      listingFeatureRepository.deleteAllInBatch(listingBean.getFeatures());

      listingFeatureRepository.flush();

      List<ListingFeatureBean> features = featureIds.stream()
              .map(featureId -> ListingFeatureBean.builder()
                                              .featureId(featureId)
                                              .listingId(listingId)
                                              .build())
              .collect(Collectors.toList());


      listingBean.setFeatures(features);
      listingRepository.save(listingBean);
   }
}
