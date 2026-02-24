package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.faq.UpdateListingFaqDescriptionRequest;
import com.hogo.places.srvc.core.listing.faq.ListingFaqBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqDescriptionBean;
import com.hogo.places.srvc.core.listing.faq.ListingFaqRepository;
import com.hogo.places.srvc.core.listing.faq.ListingFaqService;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListingFaqServiceImplTest implements WithAssertions {

   private ListingFaqService listingFaqService;
   @Mock
   private ListingRepository listingRepository;
   @Mock
   private ListingFaqRepository listingFaqRepository;

   private static final Long USER_ID = 1L;
   private static final Long LISTING_ID = 1L;
   private static final Long FAQ_ID = 1L;
   private static final String QUESTION_FR = "Comment tu t'appelles?";
   private static final String QUESTION_EN = "What's your name";
   private static final String ANSWER_FR = "toto";
   private static final String ANSWER_EN = "toto";
   @Captor
   private ArgumentCaptor<ListingFaqBean> listingFaqBeanArgumentCaptor_save;
   @Captor
   private ArgumentCaptor<ListingFaqBean> listingFaqBeanArgumentCaptor_saveAndFlush;

   @BeforeEach
   public void setUp(){
      listingFaqService = new ListingFaqServiceImpl(listingRepository, listingFaqRepository);
   }

   @Test
   void createFaq() {
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      ListingFaqDescriptionBean listingFaqDescriptionBean_fr = new ListingFaqDescriptionBean();
      listingFaqDescriptionBean_fr.setId(1L);
      listingFaqDescriptionBean_fr.setFaqId(FAQ_ID);
      listingFaqDescriptionBean_fr.setName(QUESTION_FR);
      listingFaqDescriptionBean_fr.setDescription(ANSWER_FR);
      listingFaqDescriptionBean_fr.setLanguage(Language.FR);

      ListingFaqDescriptionBean listingFaqDescriptionBean_en = new ListingFaqDescriptionBean();
      listingFaqDescriptionBean_en.setId(2L);
      listingFaqDescriptionBean_en.setFaqId(FAQ_ID);
      listingFaqDescriptionBean_en.setName(QUESTION_EN);
      listingFaqDescriptionBean_en.setDescription(ANSWER_EN);
      listingFaqDescriptionBean_en.setLanguage(Language.EN);
      ListingFaqBean listingFaqBean = new ListingFaqBean();

      listingFaqBean.setId(FAQ_ID);
      listingFaqBean.setListingId(LISTING_ID);
      listingFaqBean.addDescription(listingFaqDescriptionBean_en);
      listingFaqBean.addDescription(listingFaqDescriptionBean_fr);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingFaqRepository.saveAndFlush(any(ListingFaqBean.class))).thenReturn(listingFaqBean);
      when(listingFaqRepository.save(any(ListingFaqBean.class))).thenReturn(listingFaqBean);

      //Arrange
      UpdateListingFaqDescriptionRequest listingFaqDescription_fr = new UpdateListingFaqDescriptionRequest();
      listingFaqDescription_fr.setQuestion(QUESTION_FR);
      listingFaqDescription_fr.setAnswer(ANSWER_FR);
      listingFaqDescription_fr.setLanguage(Language.FR);

      UpdateListingFaqDescriptionRequest listingFaqDescription_en = new UpdateListingFaqDescriptionRequest();
      listingFaqDescription_en.setQuestion(QUESTION_EN);
      listingFaqDescription_en.setAnswer(ANSWER_EN);
      listingFaqDescription_en.setLanguage(Language.EN);

      //act
      ListingFaqBean actualListingFaq = listingFaqService.createFaq(LISTING_ID, USER_ID, List.of(listingFaqDescription_fr,
              listingFaqDescription_en));

      //assert
      assertThat(actualListingFaq).isNotNull();
      verify(listingFaqRepository).saveAndFlush(listingFaqBeanArgumentCaptor_saveAndFlush.capture());
      verify(listingFaqRepository).save(listingFaqBeanArgumentCaptor_save.capture());
      assertThat(listingFaqBeanArgumentCaptor_saveAndFlush.getValue().getListingId()).isEqualTo(LISTING_ID);
      assertThat(listingFaqBeanArgumentCaptor_save.getValue()
              .getDescriptions().get(Language.EN).getDescription()).isEqualTo(ANSWER_EN);
   }

   @Test
   void saveFaq() {
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      ListingFaqDescriptionBean listingFaqDescriptionBean_fr = new ListingFaqDescriptionBean();
      listingFaqDescriptionBean_fr.setId(1L);
      listingFaqDescriptionBean_fr.setFaqId(FAQ_ID);
      listingFaqDescriptionBean_fr.setName(QUESTION_FR);
      listingFaqDescriptionBean_fr.setDescription(ANSWER_FR);
      listingFaqDescriptionBean_fr.setLanguage(Language.FR);

      ListingFaqDescriptionBean listingFaqDescriptionBean_en = new ListingFaqDescriptionBean();
      listingFaqDescriptionBean_en.setId(2L);
      listingFaqDescriptionBean_en.setFaqId(FAQ_ID);
      listingFaqDescriptionBean_en.setName(QUESTION_EN);
      listingFaqDescriptionBean_en.setDescription(ANSWER_EN);
      listingFaqDescriptionBean_en.setLanguage(Language.EN);

      ListingFaqBean listingFaqBean = new ListingFaqBean();
      listingFaqBean.setId(FAQ_ID);
      listingFaqBean.setListingId(LISTING_ID);
      listingFaqBean.addDescription(listingFaqDescriptionBean_en);
      listingFaqBean.addDescription(listingFaqDescriptionBean_fr);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      when(listingFaqRepository.findById(anyLong())).thenReturn(Optional.of(listingFaqBean));
      when(listingFaqRepository.save(any(ListingFaqBean.class))).thenReturn(listingFaqBean);

      //Arrange
      UpdateListingFaqDescriptionRequest listingFaqDescription_fr = new UpdateListingFaqDescriptionRequest();
      listingFaqDescription_fr.setQuestion(QUESTION_FR);
      listingFaqDescription_fr.setAnswer(ANSWER_FR);
      listingFaqDescription_fr.setLanguage(Language.FR);

      UpdateListingFaqDescriptionRequest listingFaqDescription_en = new UpdateListingFaqDescriptionRequest();
      listingFaqDescription_en.setQuestion(QUESTION_EN);
      listingFaqDescription_en.setAnswer(ANSWER_EN);
      listingFaqDescription_en.setLanguage(Language.EN);

      //act
      ListingFaqBean actualListingFaq = listingFaqService.saveFaq(LISTING_ID, USER_ID, FAQ_ID,List.of(listingFaqDescription_fr,
              listingFaqDescription_en));

      //assert
      assertThat(actualListingFaq).isNotNull();
      verify(listingFaqRepository).save(listingFaqBeanArgumentCaptor_save.capture());
      assertThat(listingFaqBeanArgumentCaptor_save.getValue().getId()).isEqualTo(FAQ_ID);
      assertThat(listingFaqBeanArgumentCaptor_save.getValue().getListingId()).isEqualTo(LISTING_ID);
   }

   @Test
   void deleteFaq() {
      ListingBean listingBean = new ListingBean();
      listingBean.setId(LISTING_ID);
      listingBean.setUserId(USER_ID);

      when(listingRepository.findByIdAndUserId(anyLong(), anyLong())).thenReturn(Optional.of(listingBean));
      doNothing().when(listingFaqRepository).deleteById(anyLong());

      listingFaqService.deleteFaq(LISTING_ID, FAQ_ID, USER_ID);

      verify(listingFaqRepository).deleteById(anyLong());
   }
}