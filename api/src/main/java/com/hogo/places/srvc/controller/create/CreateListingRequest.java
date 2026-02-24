package com.hogo.places.srvc.controller.create;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hogo.places.srvc.controller.create.location.ListingLocationRequest;
import com.hogo.places.srvc.controller.create.social.ListingSocialRequest;
import org.hibernate.validator.constraints.Length;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateListingRequest {

   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\s']*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String name;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String description;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù'.,]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 255, message = "Length should be between 2 and 255")
   private String tagLine;
   @Pattern(regexp = "^([a-zA-Z0-9]{2,14})?(,[a-zA-Z0-9]{2,14}){0,9}$", flags = Pattern.Flag.CANON_EQ,
           message = "should be alphanumeric, should have characters between 2 and 14 and a max number of 10 tags is accepted")
   private String tags;
   @NotEmpty
   @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", flags = Pattern.Flag.CANON_EQ, message = "email is not valid")
   private String emailAddress;

   private BigDecimal price;

   private boolean agreed;

   @NotNull
   private Long categoryId;

   private ListingLocationRequest location;

   private List<@Valid ListingSocialRequest> socials;
   private String reCaptcha;

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getDescription() {
      return description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getTagLine() {
      return tagLine;
   }

   public void setTagLine(String tagLine) {
      this.tagLine = tagLine;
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

   public Long getCategoryId() {
      return categoryId;
   }

   public void setCategoryId(Long categoryId) {
      this.categoryId = categoryId;
   }

   public ListingLocationRequest getLocation() {
      return location;
   }

   public void setLocation(ListingLocationRequest location) {
      this.location = location;
   }

   public List<ListingSocialRequest> getSocials() {
      return socials;
   }

   public void setSocials(List<ListingSocialRequest> socials) {
      this.socials = socials;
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

   public String getReCaptcha() {
      return reCaptcha;
   }

   public void setReCaptcha(String reCaptcha) {
      this.reCaptcha = reCaptcha;
   }
}
