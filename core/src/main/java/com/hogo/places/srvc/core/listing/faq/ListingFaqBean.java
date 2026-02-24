package com.hogo.places.srvc.core.listing.faq;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "listing_faqs")
@Table(name = "listing_faqs")
public class ListingFaqBean extends BaseBean {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "listing_faqs_id_sequence", sequenceName = "listing_faqs_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_faqs_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   @OneToMany(mappedBy = "faqId", targetEntity = ListingFaqDescriptionBean.class,
           cascade ={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
   @MapKey(name = "language")
   private Map<Language, ListingFaqDescriptionBean> descriptions = new HashMap();


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getListingId() {
      return listingId;
   }

   public void setListingId(Long listingId) {
      this.listingId = listingId;
   }

   public void addDescription(ListingFaqDescriptionBean description) {
      descriptions.put(description.getLanguage(), description);
   }

   public Map<Language, ListingFaqDescriptionBean> getDescriptions() {
      return Collections.unmodifiableMap(descriptions);
   }

   public void setDescriptions(Map<Language, ListingFaqDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }
}
