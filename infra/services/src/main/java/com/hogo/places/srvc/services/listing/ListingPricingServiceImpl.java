package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.pricing.UpdateListingPricingRequest;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListingPricingServiceImpl implements ListingPricingService {
   private ListingRepository listingRepository;
   private ListingPricingRepository listingPricingRepository;

   public ListingPricingServiceImpl(ListingRepository listingRepository, ListingPricingRepository listingPricingRepository) {
      this.listingRepository = listingRepository;
      this.listingPricingRepository = listingPricingRepository;
   }

   @Transactional
   @Override
   public ListingPricingBean create(Long listingId, Long actingUserId,
                                    UpdateListingPricingRequest updateListingPricingRequest) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }
      ListingPricingBean listingPricingBean = listingPricingRepository.findByListingIdAndType(listingId,
              updateListingPricingRequest.getType()).orElse(null);

      if(listingPricingBean == null){
         listingPricingBean = new ListingPricingBean();
         listingPricingBean.setListingId(listingId);
         listingPricingBean.setType(updateListingPricingRequest.getType());
         listingPricingBean.setMaxPrice(updateListingPricingRequest.getMaxPrice());
         listingPricingBean.setMinPrice(updateListingPricingRequest.getMinPrice());
         listingPricingBean.setCurrencyId(updateListingPricingRequest.getCurrencyId());
         listingPricingBean = listingPricingRepository.saveAndFlush(listingPricingBean);
      }

      return listingPricingBean;
   }

   @Override
   public ListingPricingBean save(Long listingId, Long actingUserId, Long pricingId, UpdateListingPricingRequest updateListingPricingRequest) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      ListingPricingBean listingPricingBean = listingPricingRepository.findById(pricingId)
              .orElseThrow(() -> new ResourceNotFound("pricing not found : listing.id '" + listingId + "' " +
              ", pricing.id '" + pricingId + "'"));

      listingPricingBean.setListingId(listingId);
      listingPricingBean.setType(updateListingPricingRequest.getType());
      listingPricingBean.setMaxPrice(updateListingPricingRequest.getMaxPrice());
      listingPricingBean.setMinPrice(updateListingPricingRequest.getMinPrice());
      listingPricingBean.setCurrencyId(updateListingPricingRequest.getCurrencyId());

      return listingPricingRepository.save(listingPricingBean);
   }

   @Override
   public ListingPricingBean findByListingId(Long listingId) {
      ListingPricingBean listingPricingBean = listingPricingRepository.findByListingId(listingId).orElse(null);
      return listingPricingBean;
   }
}
