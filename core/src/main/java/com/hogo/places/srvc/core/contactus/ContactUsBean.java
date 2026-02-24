package com.hogo.places.srvc.core.contactus;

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


@Entity(name = "contact_us")
@Table(name = "contact_us")
public class ContactUsBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "contact_us_id_sequence", sequenceName = "contact_us_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "contact_us_id_sequence")
   private Long id;
   private String name;
   @Column(name = "email_address", nullable = false)
   private String emailAddress;
   private String message;
   @Enumerated(EnumType.STRING)
   private Language language;
   @Column(name = "creation_date", nullable = false)
   private LocalDateTime creationDate;
   @Column(name = "confirmed_date")
   private LocalDateTime confirmedDate;
   private boolean confirmed;
   private boolean deleted;


   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getEmailAddress() {
      return emailAddress;
   }

   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }

   public String getMessage() {
      return message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public Language getLanguage() {
      return language;
   }

   public void setLanguage(Language language) {
      this.language = language;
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

   @PrePersist
   public void prePersistCreationDate(){
      creationDate = LocalDateTime.now();
   }
}
