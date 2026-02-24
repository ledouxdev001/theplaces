package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeBean;
import com.hogo.places.srvc.core.listing.badge.ListingBadgeRepository;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteRepository;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ListingFavouriteServiceImpl implements ListingFavouriteService {
   private ListingFavouriteRepository listingFavouriteRepository;
   private ListingBadgeRepository listingBadgeRepository;

   public ListingFavouriteServiceImpl(ListingFavouriteRepository listingFavouriteRepository, ListingBadgeRepository listingBadgeRepository) {
      this.listingFavouriteRepository = listingFavouriteRepository;
      this.listingBadgeRepository = listingBadgeRepository;
   }

   @Override
   public ListingFavouriteBean create(Long userId, Long listingId) {
      Optional<ListingFavouriteBean> optionalFavouriteListingBean = listingFavouriteRepository
              .findByListingIdAndUserId(listingId, userId);
      if(optionalFavouriteListingBean.isPresent()) {
         return optionalFavouriteListingBean.get();
      }

      ListingFavouriteBean listingFavouriteBean = new ListingFavouriteBean();
      listingFavouriteBean.setUserId(userId);
      listingFavouriteBean.setListingId(listingId);

      ListingBadgeBean listingBadgeBean = listingBadgeRepository.findByListingId(listingId).orElse(null);
      if(listingBadgeBean == null){
         listingBadgeBean = new ListingBadgeBean();
         listingBadgeBean.setListingId(listingId);
         listingBadgeBean.setFavourites(0L);
         listingBadgeBean.setReviewCount(0L);
      }
      listingBadgeBean.setFavourites(listingBadgeBean.getFavourites() + 1L);
      listingBadgeRepository.save(listingBadgeBean);

      return listingFavouriteRepository.saveAndFlush(listingFavouriteBean);
   }

   @Override
   public void remove(Long userId, Long listingId) {
      ListingFavouriteBean listingFavouriteBean = listingFavouriteRepository
                                 .findByListingIdAndUserId(listingId, userId)
                                 .orElseThrow(() ->
                                   new ResourceNotFound("Favorite not found : u -> " + userId + ", l ->" + listingId));

      ListingBadgeBean listingBadgeBean = listingBadgeRepository.findByListingId(listingFavouriteBean.getListingId()).get();
      listingBadgeBean.setFavourites(listingBadgeBean.getFavourites() - 1L);
      listingBadgeRepository.save(listingBadgeBean);

      listingFavouriteRepository.delete(listingFavouriteBean);
   }

   @Override
   public List<ListingFavouriteBean> getByUserId(Long userId) {
      return listingFavouriteRepository.findByUserId(userId);
   }

   @Override
   public Optional<ListingFavouriteBean> findByListingIdAndUserId(Long listingId, Long userId) {
      return listingFavouriteRepository.findByListingIdAndUserId(listingId, userId);
   }
}