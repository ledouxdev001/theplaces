package com.hogo.places.srvc.core.system.country;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "country_localizations")
@Table(name = "country_localizations")
public class CountryLocalizationBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   private Long id;
   private String countryId;
   private String name;

   @Column(name = "language_code")
   private String languageCode;

   @Column(name = "currency_symbol_position")
   private int currencySymbolPosition;

   private String currentId;

   @Column(name = "decimal_grouping")
   private String decimalGrouping;

   @Column(name = "decimal_separator")
   private String decimalSeparator;

   @Column(name = "date_format")
   private String dateFormat;

   @Column(name = "time_format")
   private int timeFormat;

   @Column(name = "time_zone_id")
   private String timeZoneId;
   
   public Long getId() {

      return id;
   }
   public void setId(Long id) {
      this.id = id;
   }
   public String getCountryId() {
      return countryId;
   }
   public void setCountryId(String countryId) {
      this.countryId = countryId;
   }
   public String getName() {
      return name;
   }
   public void setName(String name) {
      this.name = name;
   }
   public String getLanguageCode() {
      return languageCode;
   }
   public void setLanguageCode(String languageCode) {
      this.languageCode = languageCode;
   }
   public int getCurrencySymbolPosition() {
      return currencySymbolPosition;
   }
   public void setCurrencySymbolPosition(int currencySymbolPosition) {
      this.currencySymbolPosition = currencySymbolPosition;
   }
   public String getDecimalGrouping() {
      return decimalGrouping;
   }
   public void setDecimalGrouping(String decimalGrouping) {
      this.decimalGrouping = decimalGrouping;
   }
   public String getDecimalSeparator() {
      return decimalSeparator;
   }
   public void setDecimalSeparator(String decimalSeparator) {
      this.decimalSeparator = decimalSeparator;
   }
   public String getDateFormat() {
      return dateFormat;
   }
   public void setDateFormat(String dateFormat) {
      this.dateFormat = dateFormat;
   }
   public int getTimeFormat() {
      return timeFormat;
   }
   public void setTimeFormat(int timeFormat) {
      this.timeFormat = timeFormat;
   }
   public String getTimeZoneId() {
      return timeZoneId;
   }
   public void setTimeZoneId(String timeZoneId) {
      this.timeZoneId = timeZoneId;
   }

   @Override
   public String toString() {
      return "CountryLocalizationBean [id=" + id + ", languageCode=" + languageCode + "]";
   }
}
