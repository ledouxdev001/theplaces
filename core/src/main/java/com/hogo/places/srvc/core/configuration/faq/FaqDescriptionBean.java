package com.hogo.places.srvc.core.configuration.faq;

import com.hogo.places.srvc.core.Language;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "faq_descriptions")
@Table(name = "faq_descriptions")
public class FaqDescriptionBean {
   @Id
   @SequenceGenerator(name = "faq_descriptions_id_sequence",
           sequenceName = "faq_descriptions_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "faq_descriptions_id_sequence")
   private Long id;

   @Column(name = "faq_id")
   private Long faqId;

   @Enumerated(EnumType.STRING)
   private Language language;
   private String question;
   private String answer;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getFaqId() {
      return faqId;
   }

   public void setFaqId(Long faqId) {
      this.faqId = faqId;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }

   public String getQuestion() {
      return question;
   }

   public void setQuestion(String question) {
      this.question = question;
   }

   public String getAnswer() {
      return answer;
   }

   public void setAnswer(String answer) {
      this.answer = answer;
   }
}
