package com.hogo.places.srvc.core.configuration.faq;

import java.util.Collection;
import java.util.List;

public interface FaqService {
   void save(List<AddFaqRequest> requests);

   List<FaqBean> findAll();
}
