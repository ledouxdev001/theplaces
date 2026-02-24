package com.hogo.places.srvc.services.user;

import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserRepository;
import com.hogo.places.srvc.core.user.UserService;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class GetResearchedUserServiceImplTest implements WithAssertions {
   private static final Long USERONE_ID = 1L, USERTWO_ID = 2L, USERTHREE_ID = 3L;

   @Captor
   private ArgumentCaptor<String> argumentCaptorName;
   @Captor
   private ArgumentCaptor<Pageable> pageableArgumentCaptor;
   @Mock
   private UserRepository userRepository;
   private UserService userService;

   @BeforeEach
   void setUp() {
      userService = new UserServiceImpl(userRepository, null);

      UserBean userOne = new UserBean();
      userOne.setId(USERONE_ID);
      userOne.setFirstName("Dadju");
      userOne.setLastName("France");

      UserBean userTwo = new UserBean();
      userTwo.setId(USERTWO_ID);
      userTwo.setFirstName("Ongo");
      userTwo.setFirstName("Bango");

      UserBean userThree = new UserBean();
      userThree.setId(USERTHREE_ID);
      userThree.setFirstName("Jason");
      userThree.setFirstName("Boutoile");

      Page<UserBean> userBeanPage = new PageImpl<>((List.of(userOne, userTwo, userThree)));
      Mockito.when(userRepository.findAllResearchedUsers(Mockito.anyString(),
                      Mockito.any(org.springframework.data.domain.Pageable.class)))
              .thenReturn(userBeanPage);

   }

   @Test
   void getAllResearchedUsers_When_No_Parameters() {
      String name = "op";
      Pageable pageable = PageRequest.of(1, 2, Sort.by(Sort.Direction.ASC, name));
      userService.getAllResearchedUsers(name, pageable);

      Mockito.verify(userRepository).findAllResearchedUsers(argumentCaptorName.capture(),
              pageableArgumentCaptor.capture());

      assertThat(argumentCaptorName.getValue().isEmpty());
      assertThat(pageableArgumentCaptor.getValue().getSort().isSorted());}
}