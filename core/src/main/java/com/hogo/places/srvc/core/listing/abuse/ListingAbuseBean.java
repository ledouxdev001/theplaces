package com.hogo.places.srvc.core.listing.abuse;

import com.hogo.places.srvc.core.listing.BaseBean;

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

@Entity(name = "listing_abuses")
@Table(name = "listing_abuses")
public class ListingAbuseBean extends BaseBean implements Serializable {
   private static final long serialVersionUID = 1L;
   
   @Id
   @SequenceGenerator(name = "listing_abuses_id_sequence", sequenceName = "listing_abuses_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_abuses_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @Column(name = "author_id")
   private Long authorId;

   private String message;

   @Column(nullable = false)
   @Enumerated(EnumType.STRING)
   private ListingAbuseStatus status;
   private boolean deleted;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getAuthorId() {
      return authorId;
   }

   public void setAuthorId(Long userId) {
      this.authorId = userId;
   }

   public String getMessage() {
      return message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public ListingAbuseStatus getStatus() {
      return status;
   }

   public void setStatus(ListingAbuseStatus status) {
      this.status = status;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }
}
