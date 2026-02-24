package com.hogo.places.srvc.core.system.country.zone;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity(name = "time_zones")
@Table(name = "time_zones")
@Getter
@Setter
public class TimeZoneBean implements Serializable {

   private static final long serialVersionUID = 1L;

   @Id
   @Column(unique=true, nullable=false)
   private Long id;

   @Column(name = "country_id", nullable = false)
   private String countryId;

   @Column(name = "zone_name")
   private String zoneName;

   @Column(name = "gmt_offset")
   private Integer gmtOffset;

   @Column(name = "gmt_offset_name")
   private String gmtOffsetName;

   private String abbreviation;

   @Column(name = "tz_name")
   private String tzName;

   private boolean deleted;

}
