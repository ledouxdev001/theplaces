package com.hogo.places.srvc.core.newsletter;

import com.hogo.places.srvc.core.Language;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity(name = "newsletter_contacts")
@Table(name = "newsletter_contacts")
public class NewsLetterContactBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "newsletter_contacts_id_sequence", sequenceName = "newsletter_contacts_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "newsletter_contacts_id_sequence")
   private Long id;
   @Column(name = "email_address", nullable = false)
   private String emailAddress;
   private String hash;
   @Enumerated(EnumType.STRING)
   private Language language;
   @Column(name = "http_referer")
   private String httpReferer;
   private String extra;
   private boolean confirmed;
   private boolean deleted;
   @Column(name = "creation_date", nullable = false)
   private LocalDateTime creationDate;
   @Column(name = "confirmed_date")
   private LocalDateTime confirmedDate;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getHash() {
      return hash;
   }

   public void setHash(String hash) {
      this.hash = hash;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
   }

   public String getHttpReferer() {
      return httpReferer;
   }

   public void setHttpReferer(String httpReferer) {
      this.httpReferer = httpReferer;
   }

   public String getExtra() {
      return extra;
   }

   public void setExtra(String extra) {
      this.extra = extra;
   }

   public boolean isConfirmed() {
      return confirmed;
   }

   public void setConfirmed(boolean confirmed) {
      this.confirmed = confirmed;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   public LocalDateTime getCreationDate() {
      return creationDate;
   }

   public void setCreationDate(LocalDateTime creationDate) {
      this.creationDate = creationDate;
   }

   public LocalDateTime getConfirmedDate() {
      return confirmedDate;
   }

   public void setConfirmedDate(LocalDateTime confirmedDate) {
      this.confirmedDate = confirmedDate;
   }

   @PrePersist
   public void prePersistCreationDate(){creationDate = LocalDateTime.now();}
}
