package com.hogo.places.srvc.services.customer;

import com.hogo.places.srvc.core.customer.AddCustomerRequest;
import com.hogo.places.srvc.core.customer.CustomerBean;
import com.hogo.places.srvc.core.customer.CustomerRepository;
import com.hogo.places.srvc.core.customer.CustomerService;
import com.hogo.places.srvc.core.customer.LogoImageRepository;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest implements WithAssertions {

   @Mock
   private CustomerRepository customerRepository;
   @Mock
   private LogoImageRepository logoImageRepository;
   private CustomerService customerService;
   @Captor
   private ArgumentCaptor<CustomerBean> customerBeanArgumentCaptor;


   @BeforeEach
   void setUp(){
      customerService = new CustomerServiceImpl(customerRepository, logoImageRepository);
   }

   @Test
   void testSave() {
      //arrange
      AddCustomerRequest addCustomerRequest = new AddCustomerRequest();
      addCustomerRequest.setName("name");
      addCustomerRequest.setLogo("logo");
      addCustomerRequest.setEnabled(true);
      doNothing().when(customerRepository).deleteAll();
      Mockito.when(customerRepository.save(Mockito.any(CustomerBean.class))).thenAnswer(invocationOnMock -> invocationOnMock.getArgument(0));

       customerService.save(List.of(addCustomerRequest));

      verify(customerRepository).save(customerBeanArgumentCaptor.capture());
      CustomerBean actual = customerBeanArgumentCaptor.getValue();
      assertThat(actual).isNotNull();
      assertThat(actual.getName()).isEqualTo("name");
   }

}