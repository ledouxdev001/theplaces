package com.hogo.places.srvc.core.contactus;

import java.util.List;

public interface ContactUsRepository {
   ContactUsBean save(ContactUsBean contactUsBean);
   List<ContactUsBean> findAll();
}
