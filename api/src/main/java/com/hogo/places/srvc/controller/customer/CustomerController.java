package com.hogo.places.srvc.controller.customer;

import com.hogo.places.srvc.core.customer.CustomerBean;
import com.hogo.places.srvc.core.customer.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/customers", produces = MediaType.APPLICATION_JSON_VALUE)
public class CustomerController {

   private final CustomerService customerService;

   public CustomerController(CustomerService customerService) {
      this.customerService = customerService;
   }

   @GetMapping("")
   @ResponseStatus(HttpStatus.OK)
   public GetCustomerResponse get(){
      GetCustomerResponse getCustomerResponse = new GetCustomerResponse();

      List<CustomerDto> customers = customerService.getAllAvailable()
              .stream()
              .sorted(Comparator.comparingInt(CustomerBean::getDisplayOrder))
              .map(customerBean -> CustomerDto.builder()
                      .id(customerBean.getId())
                      .name(customerBean.getName())
                      .displayOrder(customerBean.getDisplayOrder())
                      .logo(customerBean.getLogo())
                      .enabled(customerBean.isEnabled())
                      .build())
              .collect(Collectors.toList());

      getCustomerResponse.setCustomers(customers);

      return getCustomerResponse;
   }
}