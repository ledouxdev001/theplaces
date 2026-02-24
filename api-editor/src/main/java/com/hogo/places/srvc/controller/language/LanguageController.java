package com.hogo.places.srvc.controller.language;

import com.hogo.places.srvc.core.configuration.Language.LanguageService;
import com.hogo.places.srvc.core.configuration.Language.UpdateLanguageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/languages", produces = MediaType.APPLICATION_JSON_VALUE)
public class LanguageController {

   private LanguageService languageService;

   public LanguageController(LanguageService languageService) {
      this.languageService = languageService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void save(@RequestBody List<LanguageRequest> requests){
      List<UpdateLanguageRequest> languages = requests.stream()
                      .map(languageRequest -> UpdateLanguageRequest.builder()
                              .name(languageRequest.getName())
                              .code(languageRequest.getCode())
                              .enabled(languageRequest.isEnabled())
                              .build())
                     .collect(Collectors.toList());

      languageService.save(languages);
   }
}