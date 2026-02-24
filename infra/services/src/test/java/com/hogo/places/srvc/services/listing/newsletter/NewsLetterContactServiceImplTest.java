package com.hogo.places.srvc.services.listing.newsletter;
import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.newsletter.AddNewsLetterContactRequest;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactRepository;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import com.hogo.places.srvc.services.newslettercontact.NewsLetterContactServiceImpl;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NewsLetterContactServiceImplTest implements WithAssertions {
   private static final Long NEWSLETTER_ID = 1L;

   @Mock
   private NewsLetterContactRepository newsLetterContactRepository;
   @Captor
   private ArgumentCaptor<String> stringEmailArgumentCaptor;
   @Captor
   private ArgumentCaptor<NewsLetterContactBean> newsLetterContactBeanArgumentCaptor;
   private NewsLetterContactService newsLetterContactService;


   @BeforeEach
   public void setUp(){
      newsLetterContactService = new NewsLetterContactServiceImpl(newsLetterContactRepository);
   }

   @Test
   public void create_NewsLetterWhenEmailNotExistShouldSuccess() {

      //Arrange
      NewsLetterContactBean newsLetterContactBean = new NewsLetterContactBean();
      newsLetterContactBean.setId(NEWSLETTER_ID);
      newsLetterContactBean.setLanguage(Language.FR);
      newsLetterContactBean.setEmailAddress("email@email.com");
      newsLetterContactBean.setConfirmed(true);

      when(newsLetterContactRepository.findByEmail(anyString())).thenReturn(Optional.empty());
      when(newsLetterContactRepository.save(any(NewsLetterContactBean.class))).thenReturn(newsLetterContactBean);


      AddNewsLetterContactRequest addNewsLetterContactRequest = AddNewsLetterContactRequest.builder()
              .language(Language.EN)
              .hash(newsLetterContactService.hashToken("joe.email@email.com"))
              .emailAddress("joe.email@email.com")
              .build();

      //Act
      NewsLetterContactBean actualNewsLetterContactBean = newsLetterContactService
              .createNewsLetterContact(addNewsLetterContactRequest);

      //Assert
      assertThat(actualNewsLetterContactBean).isNotNull();
      assertThat(actualNewsLetterContactBean.getEmailAddress()).isEqualToIgnoringCase("joe.email@email.com");
      assertThat(actualNewsLetterContactBean.getLanguage()).isEqualByComparingTo(Language.EN);

      verify(newsLetterContactRepository).findByEmail(stringEmailArgumentCaptor.capture());
      String actualEmailArgCaptor = stringEmailArgumentCaptor.getValue();

      assertThat(actualEmailArgCaptor).isNotEmpty();
      assertThat(actualEmailArgCaptor).isEqualToIgnoringCase("joe.email@email.com");

      verify(newsLetterContactRepository).save(newsLetterContactBeanArgumentCaptor.capture());
      NewsLetterContactBean actualNewsLetterArgCaptor = newsLetterContactBeanArgumentCaptor.getValue();

      assertThat(actualNewsLetterArgCaptor).isNotNull();
      assertThat(actualNewsLetterArgCaptor.getEmailAddress()).isEqualToIgnoringCase("joe.email@email.com");
      assertThat(actualNewsLetterArgCaptor.getLanguage()).isEqualTo(Language.EN);
   }

   @Test
   public void create_NewsLetterWhenEmailExistShouldSuccess() {

      //Arrange
      when(newsLetterContactRepository.findByEmail(anyString())).thenReturn(Optional.of(new NewsLetterContactBean()));

      AddNewsLetterContactRequest addNewsLetterContactRequest = AddNewsLetterContactRequest.builder()
              .language(Language.EN)
              .hash(newsLetterContactService.hashToken("joe.email@email.com"))
              .emailAddress("joe.email@email.com")
              .build();

      //Act
      NewsLetterContactBean actualNewsLetterContactBean = newsLetterContactService
              .createNewsLetterContact(addNewsLetterContactRequest);

      //Assert
      assertThat(actualNewsLetterContactBean).isNotNull();
      assertThat(actualNewsLetterContactBean.getEmailAddress()).isNull();

      verify(newsLetterContactRepository).findByEmail(stringEmailArgumentCaptor.capture());
      String actualEmailArgCaptor = stringEmailArgumentCaptor.getValue();

      assertThat(actualEmailArgCaptor).isEqualToIgnoringCase("joe.email@email.com");
   }
}
