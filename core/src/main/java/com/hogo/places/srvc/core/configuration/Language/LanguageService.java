package com.hogo.places.srvc.core.configuration.Language;

import java.util.List;

public interface LanguageService {
   void save(List<UpdateLanguageRequest> requests);

   List<LanguageBean> get();
}
