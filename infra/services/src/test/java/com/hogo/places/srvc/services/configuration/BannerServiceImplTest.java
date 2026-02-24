package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.banner.AddBannerImageRequest;
import com.hogo.places.srvc.core.configuration.banner.AddBannerRequest;
import com.hogo.places.srvc.core.configuration.banner.BannerBean;
import com.hogo.places.srvc.core.configuration.banner.BannerImageRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerRepository;
import com.hogo.places.srvc.core.configuration.banner.BannerSection;
import com.hogo.places.srvc.core.configuration.banner.BannerService;
import com.hogo.places.srvc.core.configuration.banner.BannerType;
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
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BannerServiceImplTest implements WithAssertions {

   @Mock
   private BannerRepository bannerRepository;
   @Mock
   private BannerImageRepository bannerImageRepository;
   private BannerService bannerService;
   @Captor
   private ArgumentCaptor<BannerBean> bannerBeanArgumentCaptor;

   @BeforeEach
   void setUp() {
      bannerService = new BannerServiceImpl(bannerRepository, bannerImageRepository);
   }

   @Test
   void testSave() {
      //arrange
      AddBannerRequest addBannerRequest = AddBannerRequest.builder()
              .name("mybanner")
              .section(BannerSection.HOME)
              .type(BannerType.WEB)
              .images(List.of(AddBannerImageRequest.builder().build()))
              .build();
      when(bannerRepository.findById(anyLong())).thenReturn(Optional.empty());
      when(bannerImageRepository.findByBannerIdAndId(anyLong(), anyLong())).thenReturn(Optional.empty());
      when(bannerRepository.saveAndFlush(any(BannerBean.class))).thenAnswer(invocation -> invocation.getArgument(0));
      when(bannerRepository.save(any(BannerBean.class))).thenAnswer(invocation -> invocation.getArgument(0));

      //Act
      bannerService.save(List.of(addBannerRequest));

      //Assert
      verify(bannerRepository, times(1)).save(bannerBeanArgumentCaptor.capture());
      BannerBean bannerBeanCaptor = bannerBeanArgumentCaptor.getValue();
      assertThat(bannerBeanCaptor.getSection()).isEqualTo(BannerSection.HOME);
      assertThat(bannerBeanCaptor.getName()).isEqualTo("mybanner");
      assertThat(bannerBeanCaptor.getType()).isEqualTo(BannerType.WEB);
      assertThat(bannerBeanCaptor.getImages().size()).isEqualTo(1);
   }
}