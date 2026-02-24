package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.location.UpdateListingLocationRequest;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationRepository;
import com.hogo.places.srvc.core.listing.location.ListingLocationService;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public class ListingLocationServiceImpl implements ListingLocationService {

   private ListingRepository listingRepository;
   private ListingLocationRepository listingLocationRepository;

   public ListingLocationServiceImpl(ListingRepository listingRepository,
                                     ListingLocationRepository listingLocationRepository) {
      this.listingRepository = listingRepository;
      this.listingLocationRepository = listingLocationRepository;
   }

   @Transactional
   @Override
   public ListingLocationBean create(Long listingId, Long actingUserId,
                                     UpdateListingLocationRequest updateListingLocationRequest) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      String countryId = updateListingLocationRequest.getCountry();
      Long stateId = updateListingLocationRequest.getState();
      Long city = updateListingLocationRequest.getCity();

      ListingLocationBean listingLocationBean = listingLocationRepository.findByListingIdCountryStateCity(listingId, countryId,
              stateId, city);

      if(listingLocationBean == null) {
         listingLocationBean = new ListingLocationBean();
         listingLocationBean.setListingId(listingId);

         //TODO validate country, state, city
         listingLocationBean.setCountryId(countryId);
         listingLocationBean.setStateId(stateId);
         listingLocationBean.setCityId(city);

         listingLocationBean.setEmailAddress(updateListingLocationRequest.getEmailAddress());
         listingLocationBean.setFullAddress(updateListingLocationRequest.getFullAddress());
         listingLocationBean.setPhoneNumber(updateListingLocationRequest.getPhoneNumber());
         listingLocationBean.setWebsite(updateListingLocationRequest.getWebsite());
         listingLocationBean.setHidden(updateListingLocationRequest.isHidden());
         listingLocationBean = listingLocationRepository.saveAndFlush(listingLocationBean);
      }

      return listingLocationBean;
   }

   @Transactional
   @Override
   public ListingLocationBean save(Long listingId, Long locationId, Long actingUserId,
                                                    UpdateListingLocationRequest updateListingLocationRequest) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      String countryId = updateListingLocationRequest.getCountry();
      Long stateId = updateListingLocationRequest.getState();
      Long city = updateListingLocationRequest.getCity();
      ListingLocationBean listingLocationBean = listingLocationRepository.findByListingIdCountryStateCity(listingId,
              countryId, stateId, city);

      if(listingLocationBean != null && listingLocationBean.getId() != locationId) {
         listingLocationRepository.deleteById(listingLocationBean.getId());
      }

      listingLocationBean = listingLocationRepository.findById(locationId)
                     .orElseThrow(() -> new ResourceNotFound("Location not found : listing.id '" + listingId + "' " +
                                                               ", location.id '" + locationId + "'"));

      listingLocationBean.setCountryId(countryId);
      listingLocationBean.setStateId(stateId);
      listingLocationBean.setCityId(city);

      listingLocationBean.setEmailAddress(updateListingLocationRequest.getEmailAddress());
      listingLocationBean.setFullAddress(updateListingLocationRequest.getFullAddress());
      listingLocationBean.setPhoneNumber(updateListingLocationRequest.getPhoneNumber());
      listingLocationBean.setWebsite(updateListingLocationRequest.getWebsite());
      listingLocationBean.setHidden(updateListingLocationRequest.isHidden());
      return listingLocationRepository.save(listingLocationBean);
   }

   @Override
   public void delete(Long listingId, Long locationId, Long actingUserId) {
      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, actingUserId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      listingLocationRepository.deleteById(locationId);
   }

   @Override
   public ListingLocationBean setAsDefault(Long locationId, Long listingId, Long actingUserId) {
      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, actingUserId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      ListingLocationBean response = listingLocationRepository.getDefaultLocationByListing(listingId);
      if(response != null) {
         response.setDefaultLocation(false);
         listingLocationRepository.save(response);

         ListingLocationBean listingLocationBean = listingLocationRepository.findById(locationId).get();
         listingLocationBean.setDefaultLocation(true);
         return listingLocationRepository.save(listingLocationBean);
      }
      return null;
   }

   @Override
   public ListingLocationBean getDefaultLocation(Long listingId) {
      return listingLocationRepository.getDefaultLocationByListing(listingId);
   }
}
