package com.hogo.places.srvc.core.listing.faq;

import com.hogo.places.srvc.core.Description;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity(name = "listing_faq_descriptions")
@Table(name = "listing_faq_descriptions")
public class ListingFaqDescriptionBean extends Description implements Comparable<ListingFaqDescriptionBean> {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "listing_faq_descriptions_id_sequence",
           sequenceName = "listing_faq_descriptions_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_faq_descriptions_id_sequence")
   private Long id;

   @Column(name = "faq_id")
   private Long faqId;

   @Override
   public Long getId() {
      return this.id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getFaqId() {
      return faqId;
   }

   public void setFaqId(Long listingId) {
      this.faqId = listingId;
   }

   @Override
   public int compareTo(ListingFaqDescriptionBean o) {
      return getName().compareTo(o.getName());
   }
}
