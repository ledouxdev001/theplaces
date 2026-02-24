package com.hogo.places.srvc.core.listing;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AdvanceSearch {
   private ListingBean listingBean;
   private String name;
   private LocalDateTime creationDate;
   private BigDecimal price;

   public AdvanceSearch(ListingBean listingBean, String name, LocalDateTime creationDate, BigDecimal price) {
      this.listingBean = listingBean;
      this.name = name;
      this.creationDate = creationDate;
      this.price = price;
   }

   public ListingBean getListingBean() {
      return listingBean;
   }

   public void setListingBean(ListingBean listingBean) {
      this.listingBean = listingBean;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public LocalDateTime getCreationDate() {
      return creationDate;
   }

   public void setCreationDate(LocalDateTime creationDate) {
      this.creationDate = creationDate;
   }

   public BigDecimal getPrice() {
      return price;
   }

   public void setPrice(BigDecimal price) {
      this.price = price;
   }
}
