package com.hogo.places.srvc.controller.edit.category;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.listing.category.ListingCategoryBean;
import com.hogo.places.srvc.core.listing.category.ListingCategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RestControllerIntegrationTest
@Transactional
@Sql({"/controller/db/edit/category/listing-edit-category-create.sql",
        "/controller/db/edit/category/listing-edit-category-insert.sql"})
public class EditListingCategoryControllerIT extends AbstractRestControllerIntegrationTest {

   private static final String USER_ID = "1";
   private static final Long LISTING_ID = 1L, CATEGORY_ID_DEFAULT = 3L, CATEGORY_ID_DELETE = 2L;
   @Autowired
   private ObjectMapper objectMapper;
   @Autowired
   private MockMvc mockMvc;
   @Autowired
   private ListingCategoryRepository listingCategoryRepository;


   @Test
   public void updateCategory_givenNoValueExpectBadRequest() throws Exception {

      com.hogo.places.srvc.controller.edit.category.EditListingCategoryRequest editListingCategoryRequest = new EditListingCategoryRequest();
      MockHttpServletRequestBuilder requestBuilder = buildMockPut(null, editListingCategoryRequest);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isBadRequest());
   }


   @Test
   public void updateListingCategory_givenValueExpectAccepted() throws Exception {
      //Arrange
      EditListingCategoryRequest editListingCategoryRequest = new EditListingCategoryRequest();
      editListingCategoryRequest.setCategories(List.of(1L, 2L));

      //Action
      MockHttpServletRequestBuilder requestBuilder = buildMockPut(LISTING_ID, editListingCategoryRequest);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isAccepted());

      //Assert
      List<ListingCategoryBean> listingCategoryBeans = listingCategoryRepository.findByListingId(LISTING_ID);
      assertThat(listingCategoryBeans).isNotEmpty();
      assertThat(listingCategoryBeans.get(0).getCategoryId()).isEqualTo(1L);
      assertThat(listingCategoryBeans.get(1).getCategoryId()).isEqualTo(2L);
   }

   @Test
   public void updateSetAsDefaultCategory_givenValueExpectAccepted() throws Exception {

      //Action
      MockHttpServletRequestBuilder requestBuilder = buildMockSetDefault(LISTING_ID, CATEGORY_ID_DEFAULT);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isAccepted());

      //Assert
      ListingCategoryBean listingCategoryBean = listingCategoryRepository
              .findByListingIdAndCategoryId(LISTING_ID, CATEGORY_ID_DEFAULT).orElse(null);
      assertThat(listingCategoryBean).isNotNull();
      assertThat(listingCategoryBean.isDefaultCategory()).isTrue();
   }


   @Test
   public void deleteListingCategory_givenValueExpectAccepted() throws Exception {

      //Action
      MockHttpServletRequestBuilder requestBuilder = buildMockDelete(LISTING_ID, CATEGORY_ID_DELETE);
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());
      resultActions.andExpect(status().isNoContent());

      //Assert
      ListingCategoryBean listingCategoryBean = listingCategoryRepository
              .findByListingIdAndCategoryId(LISTING_ID, CATEGORY_ID_DELETE).orElse(null);
      assertThat(listingCategoryBean).isNull();
   }


   private MockHttpServletRequestBuilder buildMockPut(Long listingId,EditListingCategoryRequest editListingCategoryRequest)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = put("/v1/listings/"+listingId+"/categories/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingCategoryRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

   private MockHttpServletRequestBuilder buildMockDelete(Long listingId, Long categoryId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/v1/listings/" + listingId + "/categories/"+ categoryId+"/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

   private MockHttpServletRequestBuilder buildMockSetDefault(Long listingId, Long categoryId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder  requestBuilder = put("/v1/listings/" + listingId + "/categories/"+ categoryId+"/default");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

}
