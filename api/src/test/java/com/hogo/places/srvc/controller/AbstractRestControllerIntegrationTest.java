package com.hogo.places.srvc.controller;

import com.hogo.places.srvc.core.Language;
import org.assertj.core.api.WithAssertions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import javax.servlet.http.Cookie;

public abstract class AbstractRestControllerIntegrationTest implements WithAssertions {
   protected void addLanguageCookie(MockHttpServletRequestBuilder requestBuilder, Language language) {
      Cookie cookie = new Cookie("org.springframework.web.servlet.i18n.CookieLocaleResolver.LOCALE",
              language.getCode());
      requestBuilder.cookie(cookie);
   }

   protected void addUserCookie(MockHttpServletRequestBuilder requestBuilder, String userId) {
      Cookie cookie = new Cookie("placeSession", userId);
      requestBuilder.cookie(cookie);
   }
}
