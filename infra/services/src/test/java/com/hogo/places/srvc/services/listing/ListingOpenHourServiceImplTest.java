package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.EditListingOpenHourRequest;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourRepository;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHoursRequest;
import com.hogo.places.srvc.services.listing.openhour.ListingOpenHourServiceImpl;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListingOpenHourServiceImplTest implements WithAssertions {

   private ListingOpenHourServiceImpl listingOpenHourService;
   @Mock
   private ListingRepository listingRepository;
   @Mock
   private ListingOpenHourRepository listingOpenHourRepository;
   private static final Long LISTING_ID = 1L;
   private static final Long USER_ID = 1L;
   @Captor
   private ArgumentCaptor<ListingBean> listingBeanArgumentCaptor;
   @Captor
   private ArgumentCaptor<ListingOpenHourBean> listingOpenHourBeanArgumentCaptor;

   @BeforeEach
   public void setUp() {
      listingOpenHourService = new ListingOpenHourServiceImpl(listingOpenHourRepository, listingRepository);
   }

   @Test
   public void updateListingOpenHoursTest(){
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);
      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));


      when(listingRepository.save(any(ListingBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      ListingOpenHourBean listingOpenHourBean = new ListingOpenHourBean();
      listingOpenHourBean.setId(1L);
      listingOpenHourBean.setListingId(LISTING_ID);
      listingOpenHourBean.setClosed(false);
      listingOpenHourBean.setDays(DayType.SATURDAY);
      listingOpenHourBean.setOpeningHour("10:00");
      listingOpenHourBean.setClosingHour("18:00");
      when(listingOpenHourRepository.save(any(ListingOpenHourBean.class))).thenReturn(listingOpenHourBean);

      ListingOpenHoursRequest listingOpenHoursRequestFirst = new ListingOpenHoursRequest();
      listingOpenHoursRequestFirst.setDay(DayType.MONDAY);
      listingOpenHoursRequestFirst.setClosed(false);
      listingOpenHoursRequestFirst.setOpeningHour("08:00");
      listingOpenHoursRequestFirst.setClosingHour("17:00");

      ListingOpenHoursRequest listingOpenHoursRequestSecond = new ListingOpenHoursRequest();
      listingOpenHoursRequestFirst.setDay(DayType.TUESDAY);
      listingOpenHoursRequestFirst.setClosed(false);
      listingOpenHoursRequestFirst.setOpeningHour("10:00");
      listingOpenHoursRequestFirst.setClosingHour("18:00");

      ListingOpenHoursRequest listingOpenHoursRequestThird = new ListingOpenHoursRequest();
      listingOpenHoursRequestFirst.setDay(DayType.FRIDAY);
      listingOpenHoursRequestFirst.setClosed(false);
      listingOpenHoursRequestFirst.setOpeningHour("09:00");
      listingOpenHoursRequestFirst.setClosingHour("15:00");

      EditListingOpenHourRequest editListingOpenHourRequest = new EditListingOpenHourRequest();
      editListingOpenHourRequest.setOpenHours(List.of(listingOpenHoursRequestFirst, listingOpenHoursRequestSecond,
              listingOpenHoursRequestThird));
      listingOpenHourService.updateOpenHours(LISTING_ID, USER_ID, editListingOpenHourRequest);

      verify(listingRepository).findByIdAndUserId(anyLong(), anyLong());
      verify(listingRepository).save(listingBeanArgumentCaptor.capture());

      ListingBean listingBeanCaptor = listingBeanArgumentCaptor.getValue();
      assertThat(listingBeanCaptor).isNotNull();

      verify(listingOpenHourRepository, times(3)).save(listingOpenHourBeanArgumentCaptor.capture());
      ListingOpenHourBean actualOpenHours = listingOpenHourBeanArgumentCaptor.getAllValues().get(0);
      assertThat(actualOpenHours).isNotNull();

      assertThat(actualOpenHours.getDays()).isEqualTo(DayType.FRIDAY);
      assertThat(actualOpenHours.getOpeningHour()).isEqualTo("09:00");
      assertThat(actualOpenHours.getClosingHour()).isEqualTo("15:00");
   }
}
