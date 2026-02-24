package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.faq.AddFaqDescriptionRequest;
import com.hogo.places.srvc.core.configuration.faq.AddFaqRequest;
import com.hogo.places.srvc.core.configuration.faq.FaqBean;
import com.hogo.places.srvc.core.configuration.faq.FaqDescriptionBean;
import com.hogo.places.srvc.core.configuration.faq.FaqRepository;
import com.hogo.places.srvc.core.configuration.faq.FaqService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FaqServiceImpl implements FaqService {
   private final FaqRepository faqRepository;

   public FaqServiceImpl(FaqRepository faqRepository) {
      this.faqRepository = faqRepository;
   }

   @Override
   public void save(List<AddFaqRequest> addFaqRequestList) {
      faqRepository.deleteAll();

      addFaqRequestList.stream()
              .map(addFaqRequest -> {
                 FaqBean faqBean = new FaqBean();
                 faqBean.setDisplayOrder(addFaqRequest.getDisplayOrder());
                 faqBean = faqRepository.saveAndFlush(faqBean);

                 for (AddFaqDescriptionRequest addFaqDescriptionRequest
                         : addFaqRequest.getDescriptions()){
                    FaqDescriptionBean faqDescriptionBean = new FaqDescriptionBean();
                    faqDescriptionBean.setFaqId(faqBean.getId());
                    faqDescriptionBean.setLanguage(addFaqDescriptionRequest.getLanguage());
                    faqDescriptionBean.setQuestion(addFaqDescriptionRequest.getQuestion());
                    faqDescriptionBean.setAnswer(addFaqDescriptionRequest.getAnswer());
                    faqBean.addDescription(faqDescriptionBean);
                 }
                 return faqRepository.save(faqBean);
              })
              .collect(Collectors.toList());

   }

   @Override
   public List<FaqBean> findAll() {
      return faqRepository.findAll();
   }
}
