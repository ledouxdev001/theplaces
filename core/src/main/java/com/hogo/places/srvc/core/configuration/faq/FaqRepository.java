package com.hogo.places.srvc.core.configuration.faq;

import java.util.List;

public interface FaqRepository {
   FaqBean save(FaqBean  faqBean);
   List<FaqBean> findAll();
   FaqBean saveAndFlush(FaqBean faqBean);
   void deleteAll();
}
