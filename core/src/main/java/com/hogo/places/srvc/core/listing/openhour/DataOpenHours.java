package com.hogo.places.srvc.core.listing.openhour;

public class DataOpenHours {
   private Long id;
   private DayType days;
   private boolean closed;
   private String openinghour;
   private String closinghour;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public DayType getDays() {
      return days;
   }

   public void setDays(DayType days) {
      this.days = days;
   }

   public boolean isClosed() {
      return closed;
   }

   public void setClosed(boolean closed) {
      this.closed = closed;
   }

   public String getOpeninghour() {
      return openinghour;
   }

   public void setOpeninghour(String openinghour) {
      this.openinghour = openinghour;
   }

   public String getClosinghour() {
      return closinghour;
   }

   public void setClosinghour(String closinghour) {
      this.closinghour = closinghour;
   }
}
