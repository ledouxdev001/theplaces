package com.hogo.places.srvc.core.listing;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Version;
import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseBean {

   @Version
   @Column(nullable = false)
   private Long version;

   @Column(name = "creation_date", nullable = false)
   private LocalDateTime creationDate;

   @Column(name = "last_modification_date", nullable = false)
   private LocalDateTime lastModificationDate;

   @PrePersist
   public void prePersist() {
      creationDate = LocalDateTime.now();
   }

   @PreUpdate
   public void preUpdate() {
      lastModificationDate = LocalDateTime.now();
   }
}
