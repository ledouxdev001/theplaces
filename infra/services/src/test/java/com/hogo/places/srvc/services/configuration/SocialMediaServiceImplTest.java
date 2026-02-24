package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.social.AddSocialMediaRequest;
import com.hogo.places.srvc.core.configuration.social.SocialMediaBean;
import com.hogo.places.srvc.core.configuration.social.SocialMediaRepository;
import com.hogo.places.srvc.core.configuration.social.SocialMediaType;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SocialMediaServiceImplTest implements WithAssertions {
   private SocialMediaServiceImpl socialMediaService;
   @Mock
   private SocialMediaRepository socialMediaRepository;
   @Captor
   private ArgumentCaptor<SocialMediaBean> socialMediaBeanArgumentCaptor;

   @BeforeEach
   void setUp() {
      socialMediaService = new SocialMediaServiceImpl(socialMediaRepository);
   }

   @Test
   void testSave() {
      //arrange
      AddSocialMediaRequest addSocialMedia = new AddSocialMediaRequest();
      addSocialMedia.setSocialMediaType(SocialMediaType.FACEBOOK);
      addSocialMedia.setIcon("fab fa-instagram");
      when(socialMediaRepository.save(any(SocialMediaBean.class))).thenAnswer(invocationOnMock -> invocationOnMock.getArgument(0));

      //act
      socialMediaService.save(List.of(addSocialMedia));

      //assert
      verify(socialMediaRepository).save(socialMediaBeanArgumentCaptor.capture());
      assertThat(socialMediaBeanArgumentCaptor.getValue().getType()).isEqualTo(SocialMediaType.FACEBOOK);
      assertThat(socialMediaBeanArgumentCaptor.getValue().getIcon()).isEqualTo("fab fa-instagram");
   }

   @Test
   public void get() {
      //arrange
      SocialMediaBean socialMediaBean = new SocialMediaBean();
      socialMediaBean.setId("facebook");
      socialMediaBean.setIcon("la la-facebook");
      socialMediaBean.setType(SocialMediaType.FACEBOOK);
      socialMediaBean.setVisible(true);

      List<SocialMediaBean> socialMediaBeans = List.of(socialMediaBean);
      when(socialMediaRepository.findAll()).thenReturn(socialMediaBeans);

      //act
      List<SocialMediaBean> actualSocialMedia = socialMediaService.findVisibleIsTrue();

      //assert
      assertThat(actualSocialMedia).isNotEmpty();
      verify(socialMediaRepository).findAll();
      assertThat(actualSocialMedia.size()).isEqualTo(1);
   }
}