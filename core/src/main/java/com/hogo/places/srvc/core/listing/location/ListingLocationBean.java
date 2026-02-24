package com.hogo.places.srvc.core.listing.location;

import com.hogo.places.srvc.core.listing.BaseBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
@Entity(name = "listing_locations")
@Table(name = "listing_locations")
public class ListingLocationBean extends BaseBean {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "listing_locations_id_sequence", sequenceName = "listing_locations_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_locations_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @Column(name = "country_id")
   private String countryId;

   @Column(name = "state_id")
   private Long stateId;

   @Column(name = "city_id")
   private Long cityId;

   private boolean hidden;

   @Column(name = "default_location")
   private boolean defaultLocation;

   @Column(name = "full_address")
   private String fullAddress;

   @Column(name = "phone_number")
   private String phoneNumber;

   @Column(name = "email_address")
   private String emailAddress;

   @Column(name = "website")
   private String website;
   private boolean deleted;

   @Override
   public void prePersist() {
      super.prePersist();
   }

   @Override
   public void preUpdate() {
      super.preUpdate();
   }
}
