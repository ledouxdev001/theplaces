package com.hogo.places.srvc.controller.edit.description;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingDescriptionBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.UpdateListingDescriptionRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/edit/description/listing-edit-description-create.sql",
        "/controller/db/edit/description/listing-edit-description-insert.sql"})
public class EditListingDescriptionControllerIT extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "1";
   private static final Language languageAsId = Language.EN;
   private static final Long LISTING_ID = 1L;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingRepository listingRepository;


   @Test
   public void updateDescriptions_givenWrongValueExpectBadRequest() throws Exception {
      //listing
      EditListingDescriptionRequest descriptionBeanFR = new EditListingDescriptionRequest();
      //has wrong value
      descriptionBeanFR.setDescription("descri;ption");
      descriptionBeanFR.setLanguage(Language.FR);
      //has wrong value
      descriptionBeanFR.setTags("tag=1,tag2,tag3");
      descriptionBeanFR.setName("Le titre");
      descriptionBeanFR.setTagLine("La tag line");

      MockHttpServletRequestBuilder requestBuilder = buildMock(descriptionBeanFR, LISTING_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void updateDescriptions_givenValueExpectAccepted() throws Exception {
      //listing
      EditListingDescriptionRequest descriptionBeanFR = new EditListingDescriptionRequest();
      descriptionBeanFR.setDescription("description");
      descriptionBeanFR.setLanguage(Language.FR);
      descriptionBeanFR.setTags("tag1,tag2,tag3");
      descriptionBeanFR.setName("Le titre");
      descriptionBeanFR.setTagLine("La tag line");

      MockHttpServletRequestBuilder requestBuilder = buildMock(descriptionBeanFR, LISTING_ID);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      resultActions.andExpect(status().isAccepted());

      List<ListingBean> listings = listingRepository.findAll();
      assertThat(listings).isNotEmpty();
      ListingBean listingBean = listings.get(0);
      Map<Language, ListingDescriptionBean> descriptions = listingBean.getDescriptions();
      assertThat(descriptions).isNotNull();
      ListingDescriptionBean descriptionBean = descriptions.get(Language.FR);
      assertThat(descriptionBean).isNotNull();
      assertThat(descriptionBean.getName()).isEqualTo("Le titre");
      assertThat(descriptionBean.getTagLine()).isEqualTo("La tag line");
      assertThat(descriptionBean.getDescription()).isEqualTo("description");
   }
   private MockHttpServletRequestBuilder buildMock(EditListingDescriptionRequest editListingDescRequest, Long listingId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/"+ listingId+"/descriptions");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingDescRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }
}
