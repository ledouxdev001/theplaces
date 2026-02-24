package com.hogo.places.srvc.controller.claim;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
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
@Sql({"/controller/db/claim/listing-claim-create.sql", "/controller/db/claim/listing-claim-create-insert.sql"})
public class ListingClaimControllerIT extends AbstractRestControllerIntegrationTest {
   private static final Long LISTING_ID = 1L;
   private static final String USER_ID = "1";

   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private ListingClaimRepository listingClaimRepository;

   @Test
   public void create_givenWrongValueExpectBadRequest() throws Exception {
      //Arrange
      CreateListingClaimRequest createListingClaimRequest = new CreateListingClaimRequest();
      //message with wrong value
      createListingClaimRequest.setMessage("cla=im mess=age");
      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingClaimRequest);

      //Act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isBadRequest());
   }

   @Test
   public void create_givenValueExpectCreated() throws Exception {
      //Arrange
      CreateListingClaimRequest createListingClaimRequest = new CreateListingClaimRequest();
      createListingClaimRequest.setMessage("claim message");
      MockHttpServletRequestBuilder requestBuilder = buildMock(createListingClaimRequest);

      //Act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //Assert
      resultActions.andExpect(status().isCreated());
      Optional<ListingClaimBean> listingClaimBeanOptional = listingClaimRepository.findByListingId(LISTING_ID);
      assertThat(listingClaimBeanOptional).isPresent();
      ListingClaimBean listingClaimBean = listingClaimBeanOptional.get();
      assertThat(listingClaimBean.getAuthorId()).isEqualTo(Long.parseLong(USER_ID));
      assertThat(listingClaimBean.getMessage()).isEqualTo("claim message");
   }

   private MockMultipartHttpServletRequestBuilder buildMock(CreateListingClaimRequest createListingClaimRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/listings/" + LISTING_ID + "/claims");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(createListingClaimRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.EN);
      addUserCookie(requestBuilder, USER_ID);

      return requestBuilder;
   }

}
