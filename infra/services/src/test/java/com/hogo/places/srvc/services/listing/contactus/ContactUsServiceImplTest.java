package com.hogo.places.srvc.services.listing.contactus;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.contactus.AddContactUsRequest;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.contactus.ContactUsRepository;
import com.hogo.places.srvc.core.contactus.ContactUsService;
import com.hogo.places.srvc.services.contactus.ContactUsServiceImpl;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ContactUsServiceImplTest implements WithAssertions {
   @Captor
   private ArgumentCaptor<ContactUsBean> usBeanArgumentCaptor;
   @Mock
   private ContactUsRepository contactUsRepository;
   private ContactUsService contactUsService;

   @BeforeEach
   public void setUp() {
      contactUsService = new ContactUsServiceImpl(contactUsRepository);

      ContactUsBean contactUsBean = new ContactUsBean();
      contactUsBean.setId(1L);
      contactUsBean.setName("Name");
      contactUsBean.setEmailAddress("name@email.com");
      contactUsBean.setMessage("We all got this message.");

      when(contactUsRepository.save(any(ContactUsBean.class))).thenReturn(contactUsBean);
   }

   @Test
   public void contactUs_shouldSuccess() {
      AddContactUsRequest addContactUsRequest = new AddContactUsRequest();
      addContactUsRequest.setName("Name Jr");
      addContactUsRequest.setEmailAddress("name@email.com");
      addContactUsRequest.setMessage("This is my message.");
      addContactUsRequest.setLanguage(Language.EN);

      ContactUsBean actualContactUsBean = contactUsService.create(addContactUsRequest);

      assertThat(actualContactUsBean).isNotNull();
      assertThat(actualContactUsBean.getMessage()).isEqualToIgnoringCase("We all got this message.");

      verify(contactUsRepository).save(usBeanArgumentCaptor.capture());
      ContactUsBean captureContactUsBean = usBeanArgumentCaptor.getValue();

      assertThat(captureContactUsBean).isNotNull();
      assertThat(captureContactUsBean.getMessage()).isEqualToIgnoringCase("This is my message.");
      assertThat(captureContactUsBean.getName()).isEqualToIgnoringCase("Name Jr");
   }
}
