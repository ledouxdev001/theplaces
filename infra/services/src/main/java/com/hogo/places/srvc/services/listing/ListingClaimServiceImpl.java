package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.listing.claim.AddListingClaimRequest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimService;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.claim.ListingClaimTo;
import com.hogo.places.srvc.core.listing.claim.UserClaimTo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public class ListingClaimServiceImpl implements ListingClaimService {

   private ListingClaimRepository listingClaimRepository;

   public ListingClaimServiceImpl(ListingClaimRepository listingClaimRepository) {
      this.listingClaimRepository = listingClaimRepository;
   }

   @Override
   public ListingClaimBean create(AddListingClaimRequest addListingClaimRequest) {
      ListingClaimBean listingClaimBean = new ListingClaimBean();
      listingClaimBean.setAuthorId(addListingClaimRequest.getUserId());
      listingClaimBean.setListingId(addListingClaimRequest.getListingId());
      listingClaimBean.setMessage(addListingClaimRequest.getMessage());
      listingClaimBean.setStatus(ListingClaimStatus.NEW);
      return listingClaimRepository.saveAndFlush(listingClaimBean);
   }

   @Override
   public Page<ListingClaimTo> search(Language language, String countryId, Long cityId, ListingClaimStatus status,
                                      Pageable pageable) {
      return listingClaimRepository.search(language, countryId, cityId, status, pageable);
   }

   @Override
   public ListingClaimTo get(Long claimId, Language language) {
      return listingClaimRepository.getClaim(claimId, language);
   }

   @Override
   public List<UserClaimTo> getUserClaims(Long userId, Language language, ListingClaimStatus claimStatus) {
      return listingClaimRepository.getUserClaims(userId, language, claimStatus);
   }

   @Override
   public ListingClaimBean createFile(Long claimId, String fileLink) {
      ListingClaimBean listingClaimBean;
      Optional<ListingClaimBean> optional = listingClaimRepository.findById(claimId);
      if (optional.isPresent()){
         listingClaimBean = optional.get();
         listingClaimBean.setFileProof(fileLink);
         listingClaimBean = listingClaimRepository.save(listingClaimBean);
         return listingClaimBean;
      }
      return null;
   }

   @Override
   public void delete(Long listingId, Long claimId) {
      ListingClaimBean listingClaimBean = listingClaimRepository.findByListingIdAndId(listingId, claimId)
              .orElseThrow(() -> new ResourceNotFound("listing claim not found claimId" + claimId + "for listingId" + listingId));
      listingClaimBean.setDeleted(true);
      listingClaimRepository.save(listingClaimBean);
   }

   @Override
   public ListingClaimBean changeStatusToInReview(Long claimId) {
      ListingClaimBean listingClaimBean = listingClaimRepository.findById(claimId)
              .orElseThrow(() -> new ResourceNotFound("listing claim not found claimId" + claimId));
      if (listingClaimBean.getStatus() == ListingClaimStatus.NEW) {
         listingClaimBean.setStatus(ListingClaimStatus.IN_REVIEW);
         listingClaimBean = listingClaimRepository.save(listingClaimBean);
      }
      return listingClaimBean;
   }

   @Override
   public ListingClaimBean changeStatusToClosed(Long claimId) {
      ListingClaimBean listingClaimBean = listingClaimRepository.findById(claimId)
              .orElseThrow(() -> new ResourceNotFound("listing claim not found claimId" + claimId));
      if (listingClaimBean.getStatus() == ListingClaimStatus.IN_REVIEW) {
         listingClaimBean.setStatus(ListingClaimStatus.CLOSED);
         listingClaimBean = listingClaimRepository.save(listingClaimBean);
      }
      return listingClaimBean;
   }

   @Override
   public ListingClaimBean changeStatusToReviewed(Long claimId) {
      ListingClaimBean listingClaimBean = listingClaimRepository.findById(claimId)
              .orElseThrow(() -> new ResourceNotFound("listing claim not found claimId" + claimId));
      if (listingClaimBean.getStatus() == ListingClaimStatus.NEW) {
         listingClaimBean.setStatus(ListingClaimStatus.REVIEWED);
         listingClaimBean = listingClaimRepository.save(listingClaimBean);
      }
      return listingClaimBean;
   }
}
