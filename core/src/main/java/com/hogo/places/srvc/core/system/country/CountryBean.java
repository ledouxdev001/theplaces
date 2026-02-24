package com.hogo.places.srvc.core.system.country;

import com.hogo.places.srvc.core.system.country.zone.TimeZoneBean;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity(name = "countries")
@Table(name = "countries")
public class CountryBean {
   @Id
   private String id;
   private String code;
   @Column(name = "alpha_code2")
   private String alphaCode2;
   @Column(name = "alpha_code3")
   private String alphaCode3;
   @Column(name="name_fr")
   private String nameFr;
   @Column(name="name_en")
   private String nameEn;
   @Column(name = "date_format")
   private String dateFormat;
   @Column(name = "time_format")
   private int timeFormat;
   @Column(name = "default_currency_id")
   private String defaultCurrencyId;
   private BigDecimal latitude;
   private BigDecimal longitude;
   private boolean enabled;

   @OneToMany(mappedBy="countryId", fetch = FetchType.EAGER,
           targetEntity=CountryStateBean.class, cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name = "id")
   private Map<Long, CountryStateBean> states = new HashMap<>();

   @OneToMany(mappedBy="countryId", targetEntity= TimeZoneBean.class,
           cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   private List<TimeZoneBean> timezones = new ArrayList<>();

   public String getId() {
      return id;
   }
   public void setId(String id) {
      this.id = id;
   }
   public String getCode() {
      return code;
   }
   public void setCode(String code) {
      this.code = code;
   }
   public String getAlphaCode2() {
      return alphaCode2;
   }
   public void setAlphaCode2(String alphaCode2) {
      this.alphaCode2 = alphaCode2;
   }
   public String getAlphaCode3() {
      return alphaCode3;
   }
   public void setAlphaCode3(String alphaCode3) {
      this.alphaCode3 = alphaCode3;
   }

   public String getDefaultCurrencyId() {
      return defaultCurrencyId;
   }

   public void setDefaultCurrencyId(String defaultCurrencyId) {
      this.defaultCurrencyId = defaultCurrencyId;
   }

   public String getNameFr() {
      return nameFr;
   }

   public void setNameFr(String nameFr) {
      this.nameFr = nameFr;
   }

   public String getNameEn() {
      return nameEn;
   }

   public void setNameEn(String nameEn) {
      this.nameEn = nameEn;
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

   public boolean isEnabled() {
      return enabled;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public Map<Long, CountryStateBean> getStates() {
      if(states == null) {
         states = new HashMap<Long, CountryStateBean>();
      }
      return states;
   }
   public void setStates(Map<Long, CountryStateBean> states) {
      this.states = states;
   }
   public void addState(CountryStateBean state) {
      states.put(state.getId(), state);
   }

   public BigDecimal getLatitude() {
      return latitude;
   }

   public void setLatitude(BigDecimal latitude) {
      this.latitude = latitude;
   }

   public BigDecimal getLongitude() {
      return longitude;
   }

   public void setLongitude(BigDecimal longitude) {
      this.longitude = longitude;
   }

   public Boolean getEnabled() {
      return enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public List<TimeZoneBean> getTimezones() {
      return Collections.unmodifiableList(timezones);
   }

   public void setTimezones(List<TimeZoneBean> timezones) {
      this.timezones = timezones;
   }
}
