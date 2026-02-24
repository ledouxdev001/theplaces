package com.hogo.places.srvc.core.listing.openhour;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ListingOpenHoursRequest {

   private Long id;
   private DayType day;
   private boolean closed;
   private String openingHour;
   private String closingHour;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public DayType getDay() {
      return day;
   }

   public void setDay(DayType day) {
      this.day = day;
   }

   public boolean isClosed() {
      return closed;
   }

   public void setClosed(boolean closed) {
      this.closed = closed;
   }

   public String getOpeningHour() {
      return openingHour;
   }

   public void setOpeningHour(String openingHour) {
      this.openingHour = openingHour;
   }

   public String getClosingHour() {
      return closingHour;
   }

   public void setClosingHour(String closingHour) {
      this.closingHour = closingHour;
   }
}
