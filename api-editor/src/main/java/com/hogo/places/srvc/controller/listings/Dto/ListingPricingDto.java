package com.hogo.places.srvc.controller.listings.Dto;

import com.hogo.places.srvc.core.listing.pricing.TypeOfPricing;

import java.math.BigDecimal;

public class ListingPricingDto {
   private Long id;
   private BigDecimal minPrice;
   private BigDecimal maxPrice;
   private TypeOfPricing type;
   private String currencyId;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public BigDecimal getMinPrice() {
      return minPrice;
   }

   public void setMinPrice(BigDecimal minPrice) {
      this.minPrice = minPrice;
   }

   public BigDecimal getMaxPrice() {
      return maxPrice;
   }

   public void setMaxPrice(BigDecimal maxPrice) {
      this.maxPrice = maxPrice;
   }

   public TypeOfPricing getType() {
      return type;
   }

   public void setType(TypeOfPricing type) {
      this.type = type;
   }

   public String getCurrencyId() {
      return currencyId;
   }

   public void setCurrencyId(String currencyId) {
      this.currencyId = currencyId;
   }
}
