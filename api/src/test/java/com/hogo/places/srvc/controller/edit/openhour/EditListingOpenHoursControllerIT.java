package com.hogo.places.srvc.controller.edit.openhour;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.openhour.DayType;
import com.hogo.places.srvc.core.listing.openhour.EditListingOpenHourRequest;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourBean;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHourRepository;
import com.hogo.places.srvc.core.listing.openhour.ListingOpenHoursRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import javax.transaction.Transactional;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/edit/openhours/listing-edit-openhours-create.sql",
        "/controller/db/edit/openhours/listing-edit-openhours-insert.sql"})
public class EditListingOpenHoursControllerIT extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "1";
   private static final Long LISTING_ID = 1L;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingRepository listingRepository;
   @Autowired
   private ListingOpenHourRepository listingOpenHourRepository;

   @Test
   public void update_givenNoValueExpectBadRequest() throws Exception {
      EditListingOpenHourRequest editListingOpenHourRequest = new EditListingOpenHourRequest();
      MockHttpServletRequestBuilder requestBuilder = buildMock(null, editListingOpenHourRequest);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void update_givenValueExpectAccepted() throws Exception {
      //Arrange
      EditListingOpenHourRequest editListingOpenHourRequest = new EditListingOpenHourRequest();
      editListingOpenHourRequest.setAllTimeOpened(false);
      ListingOpenHoursRequest listingOpenHoursOne = new ListingOpenHoursRequest();
      listingOpenHoursOne.setClosed(false);
      listingOpenHoursOne.setDay(DayType.THURSDAY);
      listingOpenHoursOne.setOpeningHour("10:00");
      listingOpenHoursOne.setClosingHour("17:00");
      ListingOpenHoursRequest listingOpenHoursTwo = new ListingOpenHoursRequest();
      listingOpenHoursTwo.setClosed(false);
      listingOpenHoursTwo.setDay(DayType.FRIDAY);
      listingOpenHoursTwo.setOpeningHour("08:00");
      listingOpenHoursTwo.setClosingHour("17:00");
      ListingOpenHoursRequest listingOpenHoursThree = new ListingOpenHoursRequest();
      listingOpenHoursThree.setClosed(false);
      listingOpenHoursThree.setDay(DayType.WEDNESDAY);
      listingOpenHoursThree.setOpeningHour("12:00");
      listingOpenHoursThree.setClosingHour("17:00");
      editListingOpenHourRequest.setOpenHours(List.of(listingOpenHoursOne, listingOpenHoursTwo, listingOpenHoursThree));

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMock(LISTING_ID, editListingOpenHourRequest);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isAccepted());

      ListingBean listingBean = listingRepository.findById(LISTING_ID).orElse(null);
      assertThat(listingBean).isNotNull();
      assertThat(listingBean.isAllTimeOpened()).isFalse();

      List<ListingOpenHourBean> listingOpenHourBeans = listingOpenHourRepository.findAll();
      assertThat(listingOpenHourBeans).isNotEmpty();

      assertThat(listingOpenHourBeans.size()).isEqualTo(7);
      assertThat(listingOpenHourBeans.get(4).getDays()).isEqualByComparingTo(DayType.THURSDAY);
      assertThat(listingOpenHourBeans.get(4).getOpeningHour()).isEqualToIgnoringCase("10:00");
      assertThat(listingOpenHourBeans.get(3).getDays()).isEqualByComparingTo(DayType.WEDNESDAY);
      assertThat(listingOpenHourBeans.get(3).getOpeningHour()).isEqualToIgnoringCase("12:00");
   }


   @Test
   public void update_With_givenValueAllTimeOpenedExpectAccepted() throws Exception {
      //Arrange
      EditListingOpenHourRequest editListingOpenHourRequest = new EditListingOpenHourRequest();
      editListingOpenHourRequest.setAllTimeOpened(true);
      ListingOpenHoursRequest listingOpenHoursOne = new ListingOpenHoursRequest();
      listingOpenHoursOne.setDay(DayType.THURSDAY);
      listingOpenHoursOne.setOpeningHour("");
      listingOpenHoursOne.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursTwo = new ListingOpenHoursRequest();
      listingOpenHoursTwo.setDay(DayType.FRIDAY);
      listingOpenHoursTwo.setOpeningHour("");
      listingOpenHoursTwo.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursThree = new ListingOpenHoursRequest();
      listingOpenHoursThree.setDay(DayType.WEDNESDAY);
      listingOpenHoursThree.setOpeningHour("");
      listingOpenHoursThree.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursFour = new ListingOpenHoursRequest();
      listingOpenHoursFour.setDay(DayType.SATURDAY);
      listingOpenHoursFour.setOpeningHour("");
      listingOpenHoursFour.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursFive = new ListingOpenHoursRequest();
      listingOpenHoursFive.setDay(DayType.SUNDAY);
      listingOpenHoursFive.setOpeningHour("");
      listingOpenHoursFive.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursSix = new ListingOpenHoursRequest();
      listingOpenHoursSix.setDay(DayType.MONDAY);
      listingOpenHoursSix.setOpeningHour("");
      listingOpenHoursSix.setClosingHour("");
      ListingOpenHoursRequest listingOpenHoursSeven = new ListingOpenHoursRequest();
      listingOpenHoursSeven.setDay(DayType.TUESDAY);
      listingOpenHoursSeven.setOpeningHour("");
      listingOpenHoursSeven.setClosingHour("");
      editListingOpenHourRequest.setOpenHours(List.of(listingOpenHoursOne, listingOpenHoursTwo, listingOpenHoursThree,
              listingOpenHoursFour, listingOpenHoursFive, listingOpenHoursSix, listingOpenHoursSeven));

      //Act
      MockHttpServletRequestBuilder requestBuilder = buildMock(LISTING_ID, editListingOpenHourRequest);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isAccepted());

      ListingBean listingBean = listingRepository.findById(LISTING_ID).orElse(null);
      assertThat(listingBean).isNotNull();
      assertThat(listingBean.isAllTimeOpened()).isTrue();

      List<ListingOpenHourBean> listingOpenHourBeans = listingOpenHourRepository.findAll();
      assertThat(listingOpenHourBeans).isNotEmpty();

      assertThat(listingOpenHourBeans.get(0).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(1).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(2).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(3).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(4).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(5).getOpeningHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(6).getOpeningHour()).isEqualToIgnoringCase("");

      assertThat(listingOpenHourBeans.get(0).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(1).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(2).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(3).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(4).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(5).getClosingHour()).isEqualToIgnoringCase("");
      assertThat(listingOpenHourBeans.get(6).getClosingHour()).isEqualToIgnoringCase("");
   }
   private MockHttpServletRequestBuilder buildMock(Long listingId, EditListingOpenHourRequest editListingOpenHourRequest)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/"+listingId+"/openhours/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingOpenHourRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }
}
