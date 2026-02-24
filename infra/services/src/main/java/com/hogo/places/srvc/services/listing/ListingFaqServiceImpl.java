package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.faq.UpdateListingFaqDescriptionRequest;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqDescriptionBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqRepository;
import com.hogo.places.srvc.core.listing.faq.ListingFaqService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


public class ListingFaqServiceImpl implements ListingFaqService {

   private ListingRepository listingRepository;
   private ListingFaqRepository listingFaqRepository;

   public ListingFaqServiceImpl(ListingRepository listingRepository, ListingFaqRepository listingFaqRepository) {
      this.listingFaqRepository = listingFaqRepository;
      this.listingRepository = listingRepository;
   }

   @Transactional
   @Override
   public ListingFaqBean createFaq(Long listingId, Long actingUserId,
                                                List<UpdateListingFaqDescriptionRequest> faqDescriptions) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      ListingFaqBean listingFaqBean = new ListingFaqBean();
      listingFaqBean.setListingId(listingId);
      listingFaqBean = listingFaqRepository.saveAndFlush(listingFaqBean);
      for(UpdateListingFaqDescriptionRequest updateListingFaqDescriptionRequest : faqDescriptions) {
         ListingFaqDescriptionBean listingFaqDescriptionBean = new ListingFaqDescriptionBean();
         listingFaqDescriptionBean.setFaqId(listingFaqBean.getId());
         listingFaqDescriptionBean.setLanguage(updateListingFaqDescriptionRequest.getLanguage());
         listingFaqDescriptionBean.setName(updateListingFaqDescriptionRequest.getQuestion());
         listingFaqDescriptionBean.setDescription(updateListingFaqDescriptionRequest.getAnswer());
         listingFaqBean.addDescription(listingFaqDescriptionBean);
      };

      listingFaqBean = listingFaqRepository.save(listingFaqBean);

      return listingFaqBean;
   }

   @Transactional
   @Override
   public ListingFaqBean saveFaq(Long listingId, Long actingUserId, Long faqId,
                                 List<UpdateListingFaqDescriptionRequest> faqDescriptions) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
                                  .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }
      final ListingFaqBean listingFaqBean =  listingFaqRepository.findById(faqId)
                                                                  .get();
      faqDescriptions.forEach(editListingFaqDescriptionRequest -> {
        ListingFaqDescriptionBean listingFaqDescriptionBean = listingFaqBean.getDescriptions()
                                                               .get(editListingFaqDescriptionRequest.getLanguage());
        if(listingFaqDescriptionBean == null){
           listingFaqDescriptionBean.setFaqId(listingFaqBean.getId());
           listingFaqDescriptionBean.setLanguage(editListingFaqDescriptionRequest.getLanguage());
        }
        listingFaqDescriptionBean.setName(editListingFaqDescriptionRequest.getQuestion());
        listingFaqDescriptionBean.setDescription(editListingFaqDescriptionRequest.getAnswer());
      });
      return listingFaqRepository.save(listingFaqBean);
   }

   @Transactional
   public void deleteFaq(Long listingId, Long faqId, Long actingUserId) {
      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, actingUserId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      listingFaqRepository.deleteById(faqId);
      //TODO create history
   }
}
