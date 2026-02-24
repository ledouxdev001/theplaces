package com.hogo.places.srvc.services.configuration;

import com.hogo.places.srvc.core.configuration.Language.LanguageBean;
import com.hogo.places.srvc.core.configuration.Language.LanguageRepository;
import com.hogo.places.srvc.core.configuration.Language.LanguageService;
import com.hogo.places.srvc.core.configuration.Language.UpdateLanguageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LanguageServiceImpl implements LanguageService {
   private final LanguageRepository languageRepository;

   public LanguageServiceImpl(LanguageRepository languageRepository) {
      this.languageRepository = languageRepository;
   }

   @Transactional
   @Override
   public void save(List<UpdateLanguageRequest> requests) {
      List<LanguageBean> languageBeans = languageRepository.findAll();
      languageRepository.deleteAllInBatch(languageBeans);
      languageRepository.flush();

      List<LanguageBean> languages = requests.stream()
              .map(r -> {
                 LanguageBean languageBean = new LanguageBean();
                 languageBean.setId(r.getCode().getCode());
                 languageBean.setCode(r.getCode());
                 languageBean.setName(r.getName());
                 languageBean.setEnabled(r.isEnabled());

                 return languageRepository.save(languageBean);
              })
              .collect(Collectors.toList());
   }

   @Override
   public List<LanguageBean> get() {
      return languageRepository.findAll();
   }
}
