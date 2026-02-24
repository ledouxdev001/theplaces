package com.hogo.places.srvc.controller.edit.faq;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hogo.places.srvc.controller.AbstractRestControllerIntegrationTest;
import com.hogo.places.srvc.controller.RestControllerIntegrationTest;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqDescriptionBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Transactional
@RestControllerIntegrationTest
@Sql({"/controller/db/faq/listing-faq-create.sql","/controller/db/faq/listing-faq-insert.sql"})
class EditListingFaqControllerIT extends AbstractRestControllerIntegrationTest {

   @Autowired
   private MockMvc mockMvc;

   @Autowired
   private ObjectMapper objectMapper;

   @Autowired
   private ListingFaqRepository listingFaqRepository;

   private static final Long LISTING_ID = 1L;
   private static final String QUESTION_FR = "Comment tu t'appelles?";
   private static final String QUESTION_EN = "What's your name";
   private static final String ANSWER_FR = "toto";
   private static final String ANSWER_EN = "toto";
   private static final String USER_ID = "1";


   @Test
   public void createFaq() throws Exception {
      //arrange
      EditListingFaqDescriptionRequest listingFaqDescription_fr = new EditListingFaqDescriptionRequest();
      listingFaqDescription_fr.setQuestion(QUESTION_FR);
      listingFaqDescription_fr.setAnswer(ANSWER_FR);
      listingFaqDescription_fr.setLanguage(Language.FR);

      EditListingFaqDescriptionRequest listingFaqDescription_en = new EditListingFaqDescriptionRequest();
      listingFaqDescription_en.setQuestion(QUESTION_EN);
      listingFaqDescription_en.setAnswer(ANSWER_EN);
      listingFaqDescription_en.setLanguage(Language.EN);

      EditListingFaqRequest editListingFaqRequest = new EditListingFaqRequest();
      editListingFaqRequest.setFaqDescriptions(List.of(listingFaqDescription_fr, listingFaqDescription_en));

      MockHttpServletRequestBuilder requestBuilder = buildMockPost(editListingFaqRequest);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
                                  .andDo(print());

      //assert
      resultActions.andExpect(status().isCreated());
      resultActions.andExpect(jsonPath("$.id").isNumber());
      List<ListingFaqBean> listingFaqBeans = listingFaqRepository.findAll();
      assertThat(listingFaqBeans).isNotEmpty();
      ListingFaqBean listingFaqBean = listingFaqBeans.get(0);
      Map<Language, ListingFaqDescriptionBean> descriptions = listingFaqBean.getDescriptions();
      assertThat(descriptions).isNotNull();
      ListingFaqDescriptionBean descriptionBean = descriptions.get(Language.EN);
      assertThat(descriptionBean).isNotNull();
      assertThat(descriptionBean.getName()).isEqualTo(QUESTION_EN);;
      assertThat(descriptionBean.getDescription()).isEqualTo(ANSWER_EN);
   }

   @Test
   public void saveFaq() throws Exception {
      //arrange
      final Long faqId_edit = 2L;
      EditListingFaqDescriptionRequest listingFaqDescription_fr = new EditListingFaqDescriptionRequest();
      listingFaqDescription_fr.setQuestion(QUESTION_FR);
      listingFaqDescription_fr.setAnswer("Ledoux");
      listingFaqDescription_fr.setLanguage(Language.FR);

      EditListingFaqDescriptionRequest listingFaqDescription_en = new EditListingFaqDescriptionRequest();
      listingFaqDescription_en.setQuestion(QUESTION_EN);
      listingFaqDescription_en.setAnswer(ANSWER_EN);
      listingFaqDescription_en.setLanguage(Language.EN);

      EditListingFaqRequest editListingFaqRequest = new EditListingFaqRequest();
      editListingFaqRequest.setFaqDescriptions(List.of(listingFaqDescription_fr, listingFaqDescription_en));

      MockHttpServletRequestBuilder requestBuilder = buildMockPut(LISTING_ID, editListingFaqRequest, faqId_edit);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
                                          .andDo(print());
      //assert
      resultActions.andExpect(status().isAccepted());
      ListingFaqBean listingFaqBean = listingFaqRepository.findById(faqId_edit).get();
      assertThat(listingFaqBean).isNotNull();
      assertThat(listingFaqBean.getDescriptions().get(Language.FR).getDescription()).isEqualTo("Ledoux");
   }

   @Test
   public void deleteFaq() throws Exception {
      //arrange
      final Long faqId_delete = 2L;

      MockHttpServletRequestBuilder requestBuilder = buildMockDelete(LISTING_ID, faqId_delete);

      //act
      ResultActions resultActions = mockMvc.perform(requestBuilder)
              .andDo(print());

      //assert
      resultActions.andExpect(status().isNoContent());
      Optional<ListingFaqBean> listingFaqBean = listingFaqRepository.findById(faqId_delete);
      assertThat(listingFaqBean).isEmpty();
   }

   private MockHttpServletRequestBuilder buildMockPut(Long listingId, EditListingFaqRequest editListingFaqRequest, Long faqId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder  requestBuilder = put("/v1/listings/" + listingId + "/faqs/"+ faqId+"/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingFaqRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

   private MockMultipartHttpServletRequestBuilder buildMockPost(EditListingFaqRequest editListingFaqRequest)
           throws JsonProcessingException {
      MockMultipartHttpServletRequestBuilder requestBuilder = multipart("/v1/listings/" + LISTING_ID + "/faqs/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .content(objectMapper.writeValueAsString(editListingFaqRequest))
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addLanguageCookie(requestBuilder, Language.EN);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }

   private MockHttpServletRequestBuilder buildMockDelete(Long listingId, Long faqId)
           throws JsonProcessingException {
      MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/v1/listings/" + listingId + "/faqs/"+ faqId+"/");
      requestBuilder.contentType(MediaType.APPLICATION_JSON_VALUE)
              .accept(MediaType.APPLICATION_JSON_VALUE);
      addUserCookie(requestBuilder, USER_ID);
      return requestBuilder;
   }
}
