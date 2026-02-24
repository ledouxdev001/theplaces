package com.hogo.places.srvc.controller.abuse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseBean;
import com.hogo.places.srvc.core.listing.abuse.ListingAbuseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/abuse/listing-abuse-create.sql", "/controller/db/abuse/listing-abuse-create-insert.sql"})
public class ListingAbuseControllerIT extends AbstractRestControllerIntegrationTest {
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";

   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private ListingAbuseRepository listingAbuseRepository;


   @Test
   public void create_givenWrongValueExpectBadRequest() throws Exception {
      //Arrange
      CreateListingAbuseRequest createListingAbuseRequest = new CreateListingAbuseRequest();
      //wrong message's value
      createListingAbuseRequest.setMessage("abu;se message");

      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingAbuseRequest);

      //Act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void create_givenValueExpectCreated() throws Exception {
      //Arrange
      CreateListingAbuseRequest createListingAbuseRequest = new CreateListingAbuseRequest();
      createListingAbuseRequest.setMessage("abuse message");
      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingAbuseRequest);

      //Act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isCreated());
      Optional<ListingAbuseBean> listingAbuseBeanOptional = listingAbuseRepository.findByListingId(LISTING_ID);
      assertThat(listingAbuseBeanOptional).isPresent();
      ListingAbuseBean listingAbuseBean = listingAbuseBeanOptional.get();
      assertThat(listingAbuseBean.getAuthorId()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(listingAbuseBean.getMessage()).isEqualTo("abuse message");
   }

   private MockMultipartHttpServletRequestBuilder buildMock(CreateListingAbuseRequest createListingAbuseRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/listings/" + LISTING_ID + "/abuses");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(createListingAbuseRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.EN);
      addUserCookie(requestBuilder, USER_ID);

      return requestBuilder;
   }

}
