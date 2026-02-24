package com.hogo.places.srvc.core.listing.feature;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "listing_features")
@Table(name = "listing_features")
public class ListingFeatureBean implements Serializable {
   private static final long serialVersionIUD = 1L;

   @Id
   @SequenceGenerator(name = "listing_features_id_sequence", sequenceName = "listing_features_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_features_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @Column(name = "feature_id")
   private String featureId;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getFeatureId() {
      return featureId;
   }

   public void setFeatureId(String featureId) {
      this.featureId = featureId;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }


   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      ListingFeatureBean that = (ListingFeatureBean) o;
      return id.equals(that.id);
   }

   @Override
   public int hashCode() {
      return Objects.hash(id);
   }
}
