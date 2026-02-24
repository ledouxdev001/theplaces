package com.hogo.places.srvc.core.listing.pricing;

import lombok.AllArgsConstructor;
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
import java.io.Serializable;
import java.math.BigDecimal;

@Entity(name = "listing_pricings")
@Table(name = "listing_pricings")
@NoArgsConstructor
@AllArgsConstructor
public class ListingPricingBean implements Serializable {
   private static final long serialVersionIUD = 1L;

   @Id
   @SequenceGenerator(name = "listing_pricings_id_sequence", sequenceName = "listing_pricings_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_pricings_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @Column(name = "min_price")
   private BigDecimal minPrice;

   @Column(name = "max_price")
   private BigDecimal maxPrice;

   @Enumerated(EnumType.STRING)
   private TypeOfPricing type;

   @Column(name = "currency_id")
   private String currencyId;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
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

