package com.hogo.places.srvc.services.listing.openhour;

import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.EditListingOpenHourRequest;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourRepository;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourService;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHoursRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListingOpenHourServiceImpl implements ListingOpenHourService {

   private ListingOpenHourRepository listingOpenHourRepository;
   private ListingRepository listingRepository;

   public ListingOpenHourServiceImpl(ListingOpenHourRepository listingOpenHourRepository, ListingRepository listingRepository) {
      this.listingOpenHourRepository = listingOpenHourRepository;
      this.listingRepository = listingRepository;
   }

   @Override
   public ListingOpenHourBean findListingOpenHourByDay(DayType day, Long listingId) {
      return listingOpenHourRepository.findListingOpenHourByDay(day, listingId);
   }

   @Transactional
   @Override
   public void updateOpenHours(Long listingId, Long actingUserId,
                               EditListingOpenHourRequest editListingOpenHourRequest){
      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, actingUserId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, actingUserId);
      }
      listingBean.setAllTimeOpened(editListingOpenHourRequest.isAllTimeOpened());
      listingRepository.save(listingBean);

      editListingOpenHourRequest.getOpenHours()
              .forEach(openHoursRequest -> {

                 ListingOpenHourBean listingOpenHourBean = null;
                 listingOpenHourBean = listingOpenHourRepository
                         .findListingOpenHourByDay(openHoursRequest.getDay(), listingId);

                 if(listingOpenHourBean != null){
                    updateExistentOpenHours(listingOpenHourBean, openHoursRequest);
                 }else {
                    listingOpenHourBean = updateUnExistentOpenHours(listingBean, openHoursRequest);
                 }

                 listingOpenHourRepository.save(listingOpenHourBean);
              });
   }

   private void updateExistentOpenHours(ListingOpenHourBean openHourBean,
                                                       ListingOpenHoursRequest openHoursRequest){
      openHourBean.setClosed(openHoursRequest.isClosed());
      openHourBean.setOpeningHour(openHoursRequest.getOpeningHour());
      openHourBean.setClosingHour(openHoursRequest.getClosingHour());
   }

   private ListingOpenHourBean updateUnExistentOpenHours(ListingBean listingBean, ListingOpenHoursRequest openHoursRequest){
      ListingOpenHourBean newOpenHoursBean = ListingOpenHourBean.builder()
              .listingId(listingBean.getId())
              .closed(openHoursRequest.isClosed())
              .day(openHoursRequest.getDay())
              .openingHour(openHoursRequest.getOpeningHour())
              .closingHour(openHoursRequest.getClosingHour())
              .build();
      return newOpenHoursBean;
   }
}
