package com.hogo.places.srvc.core.listing;

import com.hogo.places.srvc.core.Language;

import java.math.BigDecimal;

public class AddListingRequest {
   private Language language;
   private String name;
   private String description;
   private String tagline;

   private String tags;
   private String emailAddress;
   private BigDecimal price;
   private Long userId;

   private Long categoryId;

   private boolean agreed;

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Long getUserId() {
      return userId;
   }

   public void setUserId(Long userId) {
      this.userId = userId;
   }

   public String getDescription() {
      return description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getTagline() {
      return tagline;
   }

   public void setTagline(String tagline) {
      this.tagline = tagline;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public BigDecimal getPrice() {
      return price;
   }

   public void setPrice(BigDecimal price) {
      this.price = price;
   }

   public String getTags() {
      return tags;
   }

   public void setTags(String tags) {
      this.tags = tags;
   }

   public boolean isAgreed() {
      return agreed;
   }

   public void setAgreed(boolean agreed) {
      this.agreed = agreed;
   }

   public Long getCategoryId() {
      return categoryId;
   }

   public void setCategoryId(Long categoryId) {
      this.categoryId = categoryId;
   }
}
