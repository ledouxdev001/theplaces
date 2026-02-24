package com.hogo.places.srvc.core.listing;


import com.hogo.places.srvc.core.listing.category.CategoryListingCount;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.system.country.CityListingCount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ListingRepository {
   ListingBean saveAndFlush(ListingBean listingBean);
   ListingBean save(ListingBean listingBean);
   List<ListingBean> findAll();
   Optional<ListingBean> findById(Long id);
   Optional<ListingBean> findByIdAndUserId(Long id, Long userId);
   Optional<ListingBean> findByTitleAndLanguage(String title);
   List<CategoryListingCount> getListingCountPerCategory(String countryId, Long cityId);
   Page<AdvanceSearch> getAdvanceSearch(String countryId,
                                        BigDecimal minPrice, BigDecimal maxPrice,
                                        String title, Long categoryId, Long cityIdSet, Set<String> features,
                                        Set<BigDecimal> ratings, Boolean opCl, DayType day, String time, Pageable pageable);

   Page<ListingBean> getListings(String countryId,
                                 String title, Long categoryId, Long cityId, ListingStatus status, Pageable pageable);
   List<CityListingCount> getListingCountPerCity();

   List<ListingBean> findByUserIdAndDeleted(Long userId, boolean value);

   Optional<ListingBean> getOpCl(DayType day, String time, Long listingId);
   Page<ListingBean> getUserListing(Long userId, String title, ListingStatus status, Pageable pageable);
}
