package com.hogo.places.srvc.services.listing.social;

import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
import com.hogo.places.srvc.core.listing.social.ListingSocialRepository;
import com.hogo.places.srvc.core.listing.social.ListingSocialService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class ListingSocialServiceImpl implements ListingSocialService {

   private ListingRepository listingRepository;
   private ListingSocialRepository listingSocialRepository;

   public ListingSocialServiceImpl(ListingRepository listingRepository,
                                   ListingSocialRepository listingSocialRepository) {
      this.listingRepository = listingRepository;
      this.listingSocialRepository = listingSocialRepository;
   }

   @Override
   public ListingSocialBean create(Long listingId, Long ownerId, AddListingSocialRequest socialRequest) {
      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, ownerId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, ownerId);
      }

      ListingSocialBean listingSocialBean = new ListingSocialBean();
      listingSocialBean.setListingId(listingId);
      listingSocialBean.setSocialMediaId(socialRequest.getMediaId());
      listingSocialBean.setUrl(socialRequest.getUrl());
      listingSocialRepository.save(listingSocialBean);

      return listingSocialBean;
   }

   @Transactional
   @Override
   public void update(Long listingId, Long ownerId, List<AddListingSocialRequest> addSocialsRequest) {
      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, ownerId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, ownerId);
      }

      ListingBean listingBean = optional.get();
      listingBean.getSocialMedias()
              .forEach(s -> listingSocialRepository.deleteById(s.getId()));
      List<ListingSocialBean> socials = addSocialsRequest.stream()
              .map(listingSocialRequest -> ListingSocialBean.builder()
                      .listingId(listingId)
                      .url(listingSocialRequest.getUrl())
                      .socialMediaId(listingSocialRequest.getMediaId())
                      .build())
              .collect(Collectors.toList());
      listingBean.setSocialMedias(socials);

      listingRepository.save(listingBean);
   }
}
