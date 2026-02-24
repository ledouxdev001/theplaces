package com.hogo.places.srvc.core.configuration.Language;

import java.util.List;

public interface LanguageRepository {
   void deleteAllInBatch(Iterable<LanguageBean> entities);
   void flush();

   List<LanguageBean> findAll();

   LanguageBean save(LanguageBean languageBean);
}
