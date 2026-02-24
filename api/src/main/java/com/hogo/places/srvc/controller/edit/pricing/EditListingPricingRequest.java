package com.hogo.places.srvc.controller.edit.pricing;

import com.hogo.places.srvc.core.listing.pricing.TypeOfPricing;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;

public class EditListingPricingRequest {

   @NotNull
   @DecimalMin(value = "0.0", message = "The number should be between 0 and 999 with 2 figures after the comma")
   @DecimalMax(value = "999.99" , message = "The number should be between 0 and 999 with 2 figures after the comma")
   @Digits(integer=3, fraction=2)
   private BigDecimal minPrice;

   @DecimalMin(value = "0.0", message = "The number should be between 0 and 999 with 2 figures after the comma")
   @DecimalMax(value = "999.99" , message = "The number should be between 0 and 999 with 2 figures after the comma")
   @Digits(integer=3, fraction=2)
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
