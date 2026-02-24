package com.hogo.places.srvc.core.listing.pricing;


import com.fasterxml.jackson.annotation.JsonProperty;

public enum TypeOfPricing {
   @JsonProperty("unique")
   UNIQUE ,
   @JsonProperty("range")
   RANGE;
}