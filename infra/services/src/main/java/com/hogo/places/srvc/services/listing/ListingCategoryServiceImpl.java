package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryRepository;
import com.hogo.places.srvc.core.listing.category.ListingCategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ListingCategoryServiceImpl implements ListingCategoryService {

   private ListingCategoryRepository listingCategoryRepository;
   private ListingRepository listingRepository;

   public ListingCategoryServiceImpl(ListingCategoryRepository listingCategoryRepository, ListingRepository listingRepository) {
      this.listingCategoryRepository = listingCategoryRepository;
      this.listingRepository = listingRepository;
   }

   @Transactional
   @Override
   public void save(Long listingId, Long actingUserId, Set<Long> categoryIds) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      categoryIds.stream()
        .forEach(categoryId -> {
           Optional<ListingCategoryBean> optional = listingCategoryRepository.findByListingIdAndCategoryId(listingId,
                   categoryId);
           if(optional.isEmpty()) {
              ListingCategoryBean  listingCategoryBean = new ListingCategoryBean();
              listingCategoryBean.setListingId(listingId);
              listingCategoryBean.setCategoryId(categoryId);
              listingCategoryRepository.save(listingCategoryBean);
           }
        });
   }

   @Transactional(readOnly = true)
   @Override
   public List<ListingCategoryBean> getListingCategories(Long listingId) {
      return listingCategoryRepository.findByListingId(listingId);
   }

   @Transactional
   @Override
   public void delete(Long listingId, Long actingUserId, Long categoryId) {

      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, actingUserId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      ListingCategoryBean listingCategoryBean =  listingCategoryRepository.findByListingIdAndCategoryId(listingId,
                      categoryId)
              .orElseThrow(() ->
                      new ResourceNotFound("category not found: l -> "+ listingId +", c->"+ categoryId));

      if(!(listingCategoryBean.isDefaultCategory())) {
         listingCategoryRepository.deleteByListingIdAndCategoryId(listingId, listingCategoryBean.getCategoryId());
      }
   }

   @Transactional
   @Override
   public ListingCategoryBean setAsDefault(Long listingId, Long actingUserId, Long categoryId) {

      Optional<ListingBean> optional = listingRepository.findByIdAndUserId(listingId, actingUserId);
      if(!optional.isPresent()) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }

      Optional<ListingCategoryBean> optionalCategory  = listingCategoryRepository.getDefaultCategory(listingId);
      if(optionalCategory.isPresent()) {
         ListingCategoryBean category = optionalCategory.get();
         category.setDefaultCategory(false);
         listingCategoryRepository.save(category);
      }

      ListingCategoryBean listingCategoryBean = listingCategoryRepository.findByListingIdAndCategoryId(listingId,
              categoryId)
              .orElseThrow(() ->
                      new ResourceNotFound("category not found: l -> "+ listingId +", c->"+ categoryId));;
      listingCategoryBean.setDefaultCategory(true);
      return listingCategoryRepository.save(listingCategoryBean);
   }

   @Override
   public ListingCategoryBean getDefaultCategory(Long listingId) {
      return listingCategoryRepository.getDefaultCategory(listingId).get();
   }
}
