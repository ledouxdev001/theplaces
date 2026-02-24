package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.configuration.Language.LanguageBean;
import com.hogo.places.srvc.core.configuration.Language.LanguageRepository;
import com.hogo.places.srvc.core.configuration.Language.UpdateLanguageRequest;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LanguageServiceImplTest implements WithAssertions {

   @Mock
   private LanguageRepository languageRepository;
   private LanguageServiceImpl languageService;
   @Captor
   private ArgumentCaptor<LanguageBean> languageBeanArgumentCaptor;

   @BeforeEach
   void setUp(){
         languageService = new LanguageServiceImpl(languageRepository);
   }

   @Test
   void testUpdate() {
      LanguageBean languageBean = new LanguageBean();
      languageBean.setId(Language.EN.getCode());
      languageBean.setName("English");
      languageBean.setCode(Language.EN);
      languageBean.setEnabled(true);
      UpdateLanguageRequest updateLanguageRequest = new UpdateLanguageRequest();
      updateLanguageRequest.setCode(Language.FR);
      updateLanguageRequest.setEnabled(true);
      updateLanguageRequest.setName("Francais");
      when(languageRepository.findAll()).thenReturn(List.of(languageBean));
      doNothing().when(languageRepository).deleteAllInBatch(anyCollection());
      when(languageRepository.save(any(LanguageBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      languageService.save(List.of(updateLanguageRequest));

      verify(languageRepository).deleteAllInBatch(anyCollection());
      verify(languageRepository, times(1)).save(languageBeanArgumentCaptor.capture());
      assertThat(languageBeanArgumentCaptor.getValue()).isNotNull();
      assertThat(languageBeanArgumentCaptor.getValue().getCode()).isEqualTo(Language.FR);
   }

   @Test
   void get() {
      LanguageBean languageBean = new LanguageBean();
      languageBean.setId(Language.EN.getCode());
      languageBean.setName("English");
      languageBean.setCode(Language.EN);
      languageBean.setEnabled(true);
      when(languageRepository.findAll()).thenReturn(List.of(languageBean));

      List<LanguageBean> actualLanguageBeans = languageService.get();

      assertThat(actualLanguageBeans).isNotEmpty();
      assertThat(actualLanguageBeans.size()).isEqualTo(1);
      assertThat(actualLanguageBeans.get(0).getCode()).isEqualTo(Language.EN);
   }
}