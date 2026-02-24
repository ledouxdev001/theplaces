package com.hogo.places.srvc.core.listing.reportabuse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "report_abuse")
@Table(name = "report_abuse")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReportAbuseBean {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private  Long id;
   private String Complain;
   private Long listingId;
}
