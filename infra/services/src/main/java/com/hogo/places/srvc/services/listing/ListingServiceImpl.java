package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.AdvanceSearch;
import com.hogo.places.srvc.core.listing.ListingStatus;
import com.hogo.places.srvc.core.listing.UpdateListingDescriptionRequest;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.ListingClaimStatus;
import com.hogo.places.srvc.core.listing.location.AddListingLocationRequest;
import com.hogo.places.srvc.core.listing.AddListingRequest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.location.ListingLocationBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.ListingService;
import com.hogo.places.srvc.core.listing.category.CategoryListingCount;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingBean;
import com.hogo.places.srvc.core.listing.pricing.ListingPricingRepository;
import com.hogo.places.srvc.core.listing.pricing.TypeOfPricing;
import com.hogo.places.srvc.core.listing.social.AddListingSocialRequest;
import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
import com.hogo.places.srvc.core.system.country.CityListingCount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ListingServiceImpl implements ListingService {

   private ListingRepository listingRepository;
   private ListingPricingRepository listingPricingRepository;
   private ListingClaimRepository listingClaimRepository;

   public ListingServiceImpl(ListingRepository listingRepository, ListingPricingRepository listingPricingRepository,
                             ListingClaimRepository listingClaimRepository) {
      this.listingRepository = listingRepository;
      this.listingPricingRepository = listingPricingRepository;
      this.listingClaimRepository = listingClaimRepository;
   }

   @Transactional
   @Override
   public ListingBean create(AddListingRequest addListingRequest, AddListingLocationRequest addListingLocationRequest,
                             List<AddListingSocialRequest> addSocials) {
      ListingBean listingBean = new ListingBean();
      listingBean.setEmailAddress(addListingRequest.getEmailAddress());
      listingBean.setPrice(addListingRequest.getPrice());
      listingBean.setUserId(addListingRequest.getUserId());
      listingBean.setAgreed(addListingRequest.isAgreed());
      listingBean.setStatus(ListingStatus.DRAFT);

      listingBean = listingRepository.saveAndFlush(listingBean);

      createCategory(listingBean, addListingRequest.getCategoryId());

      createDescription(listingBean, addListingRequest);

      createLocation(listingBean, addListingLocationRequest);

      if(!addSocials.isEmpty()){
         createSocialMedias(listingBean, addSocials);
      }

      createPricing(listingBean);

      createOpenHours(listingBean);

      listingBean = listingRepository.save(listingBean);

      return listingBean;
   }


   @Override
   public ListingBean findListing(Long listingId) {
      return listingRepository.findById(listingId).orElse(null);
   }

   @Transactional(readOnly = true)
   @Override
   public Map<Long, Long> getListingCountPerCategory(String countryId, Long cityId) {
      List<CategoryListingCount> countList = listingRepository.getListingCountPerCategory(countryId, cityId);
      return countList.stream()
              .collect(Collectors.toMap(CategoryListingCount::getCategoryId, CategoryListingCount::getListingCount));
   }

   @Transactional
   @Override
   public ListingBean updateListingDescriptions(Long listingId,  Long actingUserId,
                                                UpdateListingDescriptionRequest updateListingDescriptionRequest){
      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }
      updateDescription(listingBean, updateListingDescriptionRequest);
      return listingRepository.save(listingBean);
   }

   @Override
   public Map<Long, Long> getListingCountPerCity() {
      List<CityListingCount> countList = listingRepository.getListingCountPerCity();
      return countList.stream()
              .collect(Collectors.toMap(CityListingCount::getCityId, CityListingCount::getListingCount));
   }

   @Override
   public ListingBean changeStatusToRejected(Long listingId){
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      listingBean.setStatus(ListingStatus.REJECTED);

      return listingRepository.save(listingBean);
   }


   @Override
   public List<ListingBean> findByUserId(Long userId) {
      return listingRepository.findByUserIdAndDeleted(userId, false);
   }

   private void createDescription(ListingBean listingBean, AddListingRequest addListingRequest) {
      ListingDescriptionBean listingDescriptionBean = new ListingDescriptionBean();
      listingDescriptionBean.setListingId(listingBean.getId());
      listingDescriptionBean.setDescription(addListingRequest.getDescription());
      listingDescriptionBean.setName(addListingRequest.getName());
      listingDescriptionBean.setLanguage(addListingRequest.getLanguage());
      listingDescriptionBean.setTagLine(addListingRequest.getTagline());
      listingDescriptionBean.setTags(addListingRequest.getTags());
      listingBean.addDescription(listingDescriptionBean);
   }

   private void createLocation(ListingBean listingBean, AddListingLocationRequest addListingLocationRequest) {
      ListingLocationBean locationBean = new ListingLocationBean();
      locationBean.setListingId(listingBean.getId());
      locationBean.setDefaultLocation(true);
      locationBean.setCountryId(addListingLocationRequest.getCountryId());
      locationBean.setStateId(addListingLocationRequest.getStateId());
      locationBean.setCityId(addListingLocationRequest.getCityId());
      locationBean.setFullAddress(addListingLocationRequest.getFullAddress());
      locationBean.setHidden(addListingLocationRequest.isHidden());
      locationBean.setWebsite(addListingLocationRequest.getWebsite());
      locationBean.setPhoneNumber(addListingLocationRequest.getPhoneNumber());
      locationBean.setEmailAddress(addListingLocationRequest.getEmailAddress());
      listingBean.addLocation(locationBean);
   }

   private void createSocialMedias(ListingBean listingBean, List<AddListingSocialRequest> addSocials) {
      addSocials.forEach(s -> {
         ListingSocialBean social = ListingSocialBean.builder()
                 .listingId(listingBean.getId())
                 .url(s.getUrl())
                 .socialMediaId(s.getMediaId())
                 .build();
         listingBean.addSocialMedia(social);
      });
   }

   private void createCategory(ListingBean listingBean, Long categoryId) {
      ListingCategoryBean listingCategoryBean = new ListingCategoryBean();
      listingCategoryBean.setListingId(listingBean.getId());
      listingCategoryBean.setCategoryId(categoryId);
      listingCategoryBean.setDefaultCategory(true);
      listingBean.addCategory(listingCategoryBean);
   }

   private void createOpenHours(ListingBean listingBean) {
      Map<DayType, ListingOpenHourBean> mapOpenHourBeans = Arrays.stream(DayType.values()).map(day -> {
         ListingOpenHourBean listingOpenHourBean = new ListingOpenHourBean();
         listingOpenHourBean.setDays(day);
         listingOpenHourBean.setListingId(listingBean.getId());
         listingOpenHourBean.setClosed(false);
         listingOpenHourBean.setOpeningHour("-");
         listingOpenHourBean.setClosingHour("-");
         return listingOpenHourBean;
      }).collect(Collectors.toMap(ListingOpenHourBean::getDays, Function.identity()));

      listingBean.setOpenHours(mapOpenHourBeans);
   }

   private void createPricing(ListingBean listingBean) {
      ListingPricingBean listingPricingBean = new ListingPricingBean();
      listingPricingBean.setListingId(listingBean.getId());
      listingPricingBean.setType(TypeOfPricing.UNIQUE);
      listingPricingBean.setCurrencyId("952");
      listingPricingBean.setMinPrice(BigDecimal.valueOf(0L));
      listingPricingBean.setMaxPrice(BigDecimal.valueOf(0L));

      listingPricingRepository.save(listingPricingBean);
   }

   @Override
   public Page<ListingBean> getAdvanceSearch(Language language, String countryId,
                                             BigDecimal minPrice, BigDecimal maxPrice,
                                             String title, Long categoryId, Long cityId, Set<String> features,
                                             Set<BigDecimal> ratings, Boolean opCl, DayType day, String time,
                                             Pageable pageable) {
      Page<AdvanceSearch> advanceSearchPage = listingRepository.getAdvanceSearch(countryId ,minPrice,
                                                maxPrice, title, categoryId, cityId,
                                               features, ratings, opCl, day, time, pageable);

      return advanceSearchPage.map(AdvanceSearch::getListingBean);
   }

   @Override
   public Page<ListingBean> getListings(String countryId,
                                        String title, Long categoryId, Long cityId,
                                        ListingStatus status, Pageable pageable) {

      return listingRepository.getListings(countryId ,title, categoryId, cityId, status, pageable);
   }

   @Override
   public ListingBean getOpCl(DayType day, String time, Long listingId) {
      return listingRepository.getOpCl(day, time, listingId).orElse(null);
   }

   @Override
   public void saveView(Long listingId, Long lastNumberOfView) {
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));

      listingBean.setViews(lastNumberOfView + 1);
      listingRepository.save(listingBean);
   }

   @Override
   public void delete(Long listingId, Long ownerId) {
      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, ownerId)
              .orElse(null);

      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, ownerId);
      }
      listingBean.setDeleted(true);
      listingRepository.save(listingBean);
   }

   @Override
   public ListingBean disable(Long listingId) {
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      listingBean.setEnabled(false);

      return listingRepository.save(listingBean);
   }

   @Override
   public ListingBean enable(Long listingId) {
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      listingBean.setEnabled(true);

      return listingRepository.save(listingBean);
   }

   @Override
   public ListingBean ChangeStatusToOnline(Long listingId){
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      if(listingBean.getStatus() == ListingStatus.IN_REVIEW){
         listingBean.setStatus(ListingStatus.ONLINE);
         listingBean = listingRepository.save(listingBean);
      }

      return listingBean;
   }

   @Override
   public ListingBean submitListing(Long listingId, Long userId){
      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, userId)
              .orElse(null);

      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, userId);
      }
      if(listingBean.getStatus() == ListingStatus.DRAFT){
         listingBean.setStatus(ListingStatus.WAITING_APPROVAL);
         listingBean = listingRepository.save(listingBean);
      }

      return listingBean;
   }

   @Override
   public ListingBean cancelSubmissionListing(Long listingId, Long userId){
      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, userId)
              .orElse(null);

      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, userId);
      }
      if(listingBean.getStatus() == ListingStatus.WAITING_APPROVAL){
         listingBean.setStatus(ListingStatus.DRAFT);
         listingBean = listingRepository.save(listingBean);
      }
      return listingBean;
   }

   @Override
   public ListingBean ChangeStatusToInReview(Long listingId){
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      if(listingBean.getStatus() == ListingStatus.WAITING_APPROVAL){
         listingBean.setStatus(ListingStatus.IN_REVIEW);
         listingBean = listingRepository.save(listingBean);
      }
      return listingBean;
   }

   @Override
   public boolean checkIfTitleAlreadyExist(String name){
      return listingRepository.findByTitleAndLanguage(name.toLowerCase()).isPresent();
   }

   @Override
   public void setUserAsListingAuthor(Long listingId, Long userId, Long claimId) {
      ListingBean listingBean = listingRepository.findById(listingId)
              .orElseThrow(() -> new ResourceNotFound("listing not fount listing.id '" + listingId));
      listingBean.setUserId(userId);
      listingRepository.save(listingBean);

      ListingClaimBean listingClaimBean = listingClaimRepository.findByListingIdAndId(listingId, claimId)
              .orElseThrow(()-> new ResourceNotFound("listingClaimBean not found with id =>"+ claimId));
      listingClaimBean.setStatus(ListingClaimStatus.CLOSED);
      listingClaimRepository.save(listingClaimBean);
   }

   public Page<ListingBean> getUserListing(Long userId, String title, ListingStatus status, Pageable pageable) {
      return listingRepository.getUserListing(userId, title, status, pageable);
   }

   private void updateDescription(ListingBean listingBean, UpdateListingDescriptionRequest descriptionRequest) {
      ListingDescriptionBean descriptionBean = listingBean.getDescriptions().get(descriptionRequest.getLanguage());
      if (descriptionBean != null) {
         descriptionBean.setName(descriptionRequest.getName());
         descriptionBean.setDescription(descriptionRequest.getDescription());
         descriptionBean.setListingId(listingBean.getId());
         descriptionBean.setTags(descriptionRequest.getTags());
         descriptionBean.setTagLine(descriptionRequest.getTagLine());
         listingBean.addDescription(descriptionBean);
      } else {
         ListingDescriptionBean newDescriptionBean = new ListingDescriptionBean();
         newDescriptionBean.setName(descriptionRequest.getName());
         newDescriptionBean.setDescription(descriptionRequest.getDescription());
         newDescriptionBean.setListingId(listingBean.getId());
         newDescriptionBean.setTags(descriptionRequest.getTags());
         newDescriptionBean.setTagLine(descriptionRequest.getTagLine());
         newDescriptionBean.setLanguage(descriptionRequest.getLanguage());
         listingBean.addDescription(newDescriptionBean);
      }
   }
}