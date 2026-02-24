package com.hogo.places.srvc.core.listing.pricing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateListingPricingRequest {

   private BigDecimal minPrice;
   private BigDecimal maxPrice;
   private TypeOfPricing type;
   private String currencyId;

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
