package com.hogo.places.srvc.services.customer;

import com.hogo.places.srvc.core.customer.AddCustomerRequest;
import com.hogo.places.srvc.core.customer.CustomerBean;
import com.hogo.places.srvc.core.customer.CustomerRepository;
import com.hogo.places.srvc.core.customer.CustomerService;
import com.hogo.places.srvc.core.customer.LogoImageBean;
import com.hogo.places.srvc.core.customer.LogoImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

   private  final CustomerRepository customerRepository;
   private final LogoImageRepository logoImageRepository;

   public CustomerServiceImpl(CustomerRepository customerRepository,
                              LogoImageRepository logoImageRepository) {
      this.customerRepository = customerRepository;
      this.logoImageRepository = logoImageRepository;
   }

   @Override
   @Transactional
   public void save(List<AddCustomerRequest> requests) {
      logoImageRepository.deleteAll();
      customerRepository.deleteAll();
      requests.forEach(addCustomerRequest -> {
         CustomerBean customerBean = new CustomerBean();
         customerBean.setId(addCustomerRequest.getId());
         customerBean.setName(addCustomerRequest.getName());
         customerBean.setLogo(addCustomerRequest.getLogo());
         customerBean.setEnabled(addCustomerRequest.getEnabled());
         customerBean.setDisplayOrder(addCustomerRequest.getDisplayOrder());
         customerBean = customerRepository.save(customerBean);

         if(addCustomerRequest.getAddCustomerImageRequest() != null) {
            LogoImageBean logoImageBean = new LogoImageBean();
            logoImageBean.setId(addCustomerRequest.getAddCustomerImageRequest().getId());
            logoImageBean.setCustomerId(customerBean.getId());
            logoImageBean.setOriginalName(addCustomerRequest.getAddCustomerImageRequest().getOriginalName());
            logoImageBean.setClientId(addCustomerRequest.getAddCustomerImageRequest().getClientId());
            logoImageBean.setExtension(addCustomerRequest.getAddCustomerImageRequest().getExtension());
            logoImageBean.setMimeType(addCustomerRequest.getAddCustomerImageRequest().getMimeType());
            logoImageBean.setDeleted(addCustomerRequest.getAddCustomerImageRequest().isDeleted());
            logoImageRepository.save(logoImageBean);
         }
      });
   }

   @Override
   public List<CustomerBean> getAllAvailable() {
      return customerRepository.findByDeletedIsFalseAndEnabledIsTrue();
   }
}
