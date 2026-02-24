package com.hogo.places.srvc.controller.user;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Optional;
import java.util.UUID;

@Component
public class SessionComponent {
   private static final String SESSION_NAME = "placeSession";
   private static final String REFERER = "Referer";

   public Cookie create(String value) {
      Cookie cookie = new Cookie(SESSION_NAME, value);
      cookie.setMaxAge(3600);
      cookie.setPath("/");
      getHttpResponse().addCookie(cookie);
      return cookie;
   }

   public Optional<Cookie> deleteSession() {
      Optional<Cookie> optional = find(SESSION_NAME);
      if (optional.isPresent()) {
         Cookie cookie = new Cookie(SESSION_NAME, UUID.randomUUID().toString());
         cookie.setMaxAge(0);
         cookie.setPath("/");
         getHttpResponse().addCookie(cookie);
      }
      return optional;
   }

   public String getUser() {
      String value = null;
      Optional<Cookie> optional = find(SESSION_NAME);
      if (optional.isPresent()) {
         Cookie cookie = optional.get();
         value = cookie.getValue();
      }
      return value;
   }

   public String getHttpReferer(){
      HttpServletRequest request = getHttpRequest();
      String referer = request.getHeader(REFERER);
      return referer;
   }

   private Optional<Cookie> find(String name) {
      Optional<Cookie> optional = Optional.empty();
      Cookie[] cookies = getHttpRequest().getCookies();
      if (cookies != null) {
         for(Cookie cookie : cookies) {
            if (cookie.getName().equalsIgnoreCase(name)) {
               optional = Optional.of(cookie);
               break;
            }
         }
      }
      return optional;
   }

   private HttpServletRequest getHttpRequest() {
      return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                      .getRequest();
   }

   private HttpServletResponse getHttpResponse() {
      return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
              .getResponse();
   }
}
