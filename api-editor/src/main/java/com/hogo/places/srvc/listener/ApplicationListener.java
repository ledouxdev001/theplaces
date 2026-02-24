package com.hogo.places.srvc.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;

public class ApplicationListener {
   private static final Logger LOG = LoggerFactory.getLogger(ApplicationListener.class);
   
   @EventListener(ApplicationReadyEvent.class)
   public void whenReady() {
      LOG.debug("HOGO Places Editor is up");
   }

   @EventListener(ApplicationStartedEvent.class)
   public void whenStarted() {
      LOG.debug("HOGO Places Editor started");
   }
}
