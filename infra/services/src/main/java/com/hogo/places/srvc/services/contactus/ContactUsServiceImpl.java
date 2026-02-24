package com.hogo.places.srvc.services.contactus;

import com.hogo.places.srvc.core.contactus.AddContactUsRequest;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.contactus.ContactUsRepository;
import com.hogo.places.srvc.core.contactus.ContactUsService;
import org.springframework.stereotype.Service;

@Service
public class ContactUsServiceImpl implements ContactUsService {
   private ContactUsRepository contactUsRepository;

   public ContactUsServiceImpl(ContactUsRepository contactUsRepository) {
      this.contactUsRepository = contactUsRepository;
   }

   @Override
   public ContactUsBean create(AddContactUsRequest addContactUsRequest){
      ContactUsBean contactUsBean = new ContactUsBean();
      contactUsBean.setName(addContactUsRequest.getName());
      contactUsBean.setEmailAddress(addContactUsRequest.getEmailAddress());
      contactUsBean.setMessage(addContactUsRequest.getMessage());
      contactUsBean.setLanguage(addContactUsRequest.getLanguage());
      return contactUsRepository.save(contactUsBean);
   }
}
