package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.faq.AddFaqDescriptionRequest;
import com.hogo.places.srvc.core.configuration.faq.AddFaqRequest;
import com.hogo.places.srvc.core.configuration.faq.FaqBean;
import com.hogo.places.srvc.core.configuration.faq.FaqDescriptionBean;
import com.hogo.places.srvc.core.configuration.faq.FaqRepository;
import com.hogo.places.srvc.core.configuration.faq.FaqService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FaqServiceImplTest implements WithAssertions {

   @Mock
   private FaqRepository faqRepository;
   private FaqServiceImpl faqService;
   @Captor
   private ArgumentCaptor<FaqBean> faqBeanArgumentCaptor;

   @BeforeEach
   void setUp() {
      faqService = new FaqServiceImpl(faqRepository);
   }

   @Test
   void save() {
      //arrange
      final Long FAQ_ID = 1L;
      FaqBean faqBean = new FaqBean();
      faqBean.setId(FAQ_ID);
      faqBean.setDisplayOrder(2);

      FaqDescriptionBean faqDescriptionBean_en = new FaqDescriptionBean();
      faqDescriptionBean_en.setLanguage(Language.EN);
      faqDescriptionBean_en.setFaqId(FAQ_ID);
      faqDescriptionBean_en.setQuestion("What's your name?");
      faqDescriptionBean_en.setAnswer("HOGOPLACES TEST");
      faqBean.addDescription(faqDescriptionBean_en);

      AddFaqRequest addFaqRequest = new AddFaqRequest();
      addFaqRequest.setDisplayOrder(2);
      AddFaqDescriptionRequest addFaqDescriptionRequest = new AddFaqDescriptionRequest();
      addFaqDescriptionRequest.setLanguage(Language.EN);
      addFaqDescriptionRequest.setQuestion("What's your name?");
      addFaqDescriptionRequest.setAnswer("HOGOPLACES TEST");
      addFaqRequest.setDescriptions(List.of(addFaqDescriptionRequest));
      doNothing().when(faqRepository).deleteAll();
      when(faqRepository.findAll()).thenReturn(List.of(faqBean));
      when(faqRepository.saveAndFlush(any(FaqBean.class))).thenAnswer(invocation -> invocation.getArgument(0));
      when(faqRepository.save(any(FaqBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      //act
      faqService.save(List.of(addFaqRequest));

      //assert
      verify(faqRepository).deleteAll();
      verify(faqRepository,times(1)).save(faqBeanArgumentCaptor.capture());
      assertThat(faqBeanArgumentCaptor.getValue()).isNotNull();
      assertThat(faqBeanArgumentCaptor.getValue().getDescriptions().get(Language.EN)
              .getQuestion()).isEqualToIgnoringCase("What's your name?");
   }

   @Test
   void findAll() {
      //arrange
      FaqBean faqBean = new FaqBean();
      faqBean.setId(1L);
      faqBean.setDisplayOrder(2);

      FaqDescriptionBean faqDescriptionBean_en = new FaqDescriptionBean();
      faqDescriptionBean_en.setLanguage(Language.EN);
      faqDescriptionBean_en.setFaqId(1L);
      faqDescriptionBean_en.setQuestion("What's your name?");
      faqDescriptionBean_en.setAnswer("HOGOPLACES TEST");
      faqBean.addDescription(faqDescriptionBean_en);

      when(faqRepository.findAll()).thenReturn(List.of(faqBean));

      //act
      List<FaqBean> faqBeans = faqService.findAll();

      //assert
      assertThat(faqBeans).isNotEmpty();
      verify(faqRepository).findAll();
      assertThat(faqBeans.size()).isEqualTo(1);
   }
}