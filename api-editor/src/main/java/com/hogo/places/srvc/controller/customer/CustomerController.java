package com.hogo.places.srvc.controller.customer;

import com.hogo.places.srvc.core.customer.AddCustomerImageRequest;
import com.hogo.places.srvc.core.customer.AddCustomerRequest;
import com.hogo.places.srvc.core.customer.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/customers", produces = MediaType.APPLICATION_JSON_VALUE)
public class CustomerController {

   private final CustomerService customerService;

   public CustomerController(CustomerService customerService) {
      this.customerService = customerService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code= HttpStatus.CREATED)
   public void save(@Validated @RequestBody List<CustomerRequest> customerRequests){
     List<AddCustomerRequest> addCustomerRequest  = customerRequests.stream()
                     .map(customerRequest -> AddCustomerRequest.builder()
                             .id(customerRequest.getId())
                             .name(customerRequest.getName())
                             .logo(customerRequest.getLogo())
                             .displayOrder(customerRequest.getDisplayOrder())
                             .enabled(customerRequest.isEnabled())
                             .addCustomerImageRequest(
                                     customerRequest.getCustomerImageRequest() != null ?
                                     AddCustomerImageRequest.builder()
                                     .id(customerRequest.getCustomerImageRequest().getId())
                                     .clientId(customerRequest.getCustomerImageRequest().getClientId())
                                     .originalName(customerRequest.getCustomerImageRequest().getOriginalName())
                                     .extension(customerRequest.getCustomerImageRequest().getExtension())
                                     .mimeType(customerRequest.getCustomerImageRequest().getMimeType())
                                     .deleted(customerRequest.getCustomerImageRequest().isDeleted())
                                     .build():
                                     null)
                             .build())
                             .collect(Collectors.toList());

     customerService.save(addCustomerRequest);
   }
}
