package com.hogo.places.srvc.core.configuration.faq;

import com.hogo.places.srvc.core.Language;
import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MapKey;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.util.HashMap;
import java.util.Map;

@Entity(name = "faqs")
@Table(name = "faqs")
public class FaqBean extends BaseBean {
   @Id
   @SequenceGenerator(name = "faqs_id_sequence", sequenceName = "faqs_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "faqs_id_sequence")
   private Long id;

   @Column(name = "display_order")
   private int displayOrder;
   private boolean deleted;

   @OneToMany(mappedBy = "faqId", targetEntity = FaqDescriptionBean.class,
           cascade ={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}, fetch = FetchType.EAGER)
   @MapKey(name = "language")
   private Map<Language, FaqDescriptionBean> descriptions = new HashMap();

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public int getDisplayOrder() {
      return displayOrder;
   }

   public void setDisplayOrder(int displayOrder) {
      this.displayOrder = displayOrder;
   }

   public Map<Language, FaqDescriptionBean> getDescriptions() {
      return descriptions;
   }

   public void setDescriptions(Map<Language, FaqDescriptionBean> descriptions) {
      this.descriptions = descriptions;
   }

   public void addDescription(FaqDescriptionBean faqDescriptionBean){
      descriptions.put(faqDescriptionBean.getLanguage(), faqDescriptionBean);
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }
}

