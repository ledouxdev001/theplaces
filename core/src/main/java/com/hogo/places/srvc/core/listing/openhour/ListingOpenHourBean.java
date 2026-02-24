package com.hogo.places.srvc.core.listing.openhour;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Version;
import java.io.Serializable;

@Entity(name = "listing_open_hours")
@Table(name = "listing_open_hours")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingOpenHourBean implements Serializable {
   private static final long serialVersionIUD = 1L;

   @Id
   @SequenceGenerator(name = "listing_open_hours_id_sequence", sequenceName = "listing_open_hours_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_open_hours_id_sequence")
   private Long id;

   @Version
   @Column(nullable = false)
   private Long version;
   @Enumerated(EnumType.STRING)
   @Column(name = "opened_day")
   private DayType day;
   private boolean closed;
   @Column(name = "opening_hour")
   private String openingHour;
   @Column(name = "closing_hour")
   private String closingHour;
   @Column(name = "listing_id")
   private Long listingId;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public DayType getDays() {
      return day;
   }

   public void setDays(DayType day) {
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

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }
}
