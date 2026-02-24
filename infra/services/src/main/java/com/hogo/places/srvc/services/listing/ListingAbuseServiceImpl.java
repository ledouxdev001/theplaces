package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.abuse.AddListingAbuseRequest;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseService;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseStatus;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseTo;
import com.hogo.places.srvc.core.listing.abuse.UserAbuseTo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public class ListingAbuseServiceImpl implements ListingAbuseService {

   private ListingAbuseRepository listingAbuseRepository;

   public ListingAbuseServiceImpl(ListingAbuseRepository listingAbuseRepository) {
      this.listingAbuseRepository = listingAbuseRepository;
   }

   @Override
   public ListingAbuseBean findAbuse(Long abuseId) {
      return listingAbuseRepository.findById(abuseId).orElse(null);
   }

   @Override
   public ListingAbuseBean create(AddListingAbuseRequest addListingAbuseRequest) {
      ListingAbuseBean listingAbuseBean = new ListingAbuseBean();
      listingAbuseBean.setAuthorId(addListingAbuseRequest.getUserId());
      listingAbuseBean.setListingId(addListingAbuseRequest.getListingId());
      listingAbuseBean.setMessage(addListingAbuseRequest.getMessage());
      listingAbuseBean.setStatus(ListingAbuseStatus.NEW);
      return listingAbuseRepository.saveAndFlush(listingAbuseBean);
   }

   @Override
   public Page<ListingAbuseTo> search(Language language, String countryId, Long cityId, ListingAbuseStatus status,
                                      Pageable pageable) {
      return listingAbuseRepository.search(language, countryId, cityId, status, pageable);
   }

   @Override
   public ListingAbuseTo getAbuse(Language language, Long abuseId){
      return listingAbuseRepository.getAbuse(language, abuseId);
   }

   @Override
   public ListingAbuseBean changeStatusToAccepted(Long id) {
      ListingAbuseBean listingAbuseBean = listingAbuseRepository.findById(id)
              .orElseThrow(() -> new ResourceNotFound("listing abuse not fount abuse.id '" + id));

      if(listingAbuseBean.getStatus() == ListingAbuseStatus.IN_REVIEW){
            listingAbuseBean.setStatus(ListingAbuseStatus.ACCEPTED);
            listingAbuseBean = listingAbuseRepository.save(listingAbuseBean);
      }
      return listingAbuseBean;
   }

   @Override
   public List<UserAbuseTo> getUserAbuses(Long userId, Language language) {
      return listingAbuseRepository.getUserAbuses(userId, language);
   }

   @Override
   public ListingAbuseBean changeStatusToInReview(Long id) {
      ListingAbuseBean listingAbuseBean = listingAbuseRepository.findById(id)
              .orElseThrow(() -> new ResourceNotFound("listing abuse not fount abuse.id '" + id));

      if(listingAbuseBean.getStatus() == ListingAbuseStatus.NEW){
         listingAbuseBean.setStatus(ListingAbuseStatus.IN_REVIEW);
         listingAbuseBean = listingAbuseRepository.save(listingAbuseBean);
      }
      return listingAbuseBean;
   }

   @Override
   public ListingAbuseBean changeStatusToReviewed(Long id) {
      ListingAbuseBean listingAbuseBean = listingAbuseRepository.findById(id)
              .orElseThrow(() -> new ResourceNotFound("listing abuse not fount abuse.id '" + id));

      if(listingAbuseBean.getStatus() == ListingAbuseStatus.IN_REVIEW){
         listingAbuseBean.setStatus(ListingAbuseStatus.REVIEWED);
         listingAbuseBean = listingAbuseRepository.save(listingAbuseBean);
      }
      return listingAbuseBean;
   }

   @Override
   public ListingAbuseBean changeStatusToClosed(Long id) {
      ListingAbuseBean listingAbuseBean = listingAbuseRepository.findById(id)
              .orElseThrow(() -> new ResourceNotFound("listing abuse not fount abuse.id '" + id));

      if(listingAbuseBean.getStatus() == ListingAbuseStatus.ACCEPTED || listingAbuseBean.getStatus() == ListingAbuseStatus.REVIEWED){
         listingAbuseBean.setStatus(ListingAbuseStatus.CLOSED);
         listingAbuseBean = listingAbuseRepository.save(listingAbuseBean);
      }
      return listingAbuseBean;
   }

   @Override
   public void delete(Long listingId, Long abuseId) {
      Optional<ListingAbuseBean> optional = listingAbuseRepository.findByListingIdAndId(listingId, abuseId);

      if(optional.isEmpty()){
         throw new ResourceNotFound("ListingAbuseBean with id >>>(" + abuseId + ")<<< not found for listingId >>>"
         + listingId + "<<<");
      }
      ListingAbuseBean abuseBean = optional.get();
      abuseBean.setDeleted(true);
      listingAbuseRepository.save(abuseBean);
   }
}
