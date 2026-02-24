package com.hogo.places.srvc.core.listing.claim.proof;

import com.hogo.places.srvc.core.listing.BaseBean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

@Entity(name = "claim_file_proofs")
@Table(name = "claim_file_proofs")
public class ClaimImageProofBean extends BaseBean implements Serializable {
   private static final long serialVersionUID = 1L;

   @Id
   @SequenceGenerator(name = "claim_file_proofs_id_sequence", sequenceName = "claim_file_proofs_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "claim_file_proofs_id_sequence")
   private Long id;
   @Column(name = "claim_id", nullable=false)
   private Long claimId;
   @Column(name = "client_id")
   private String clientId;
   @Column(name = "original_name")
   private String originalName;

   private String extension;

   @Column(name = "mime_type")
   private String mimeType;

   private boolean deleted;

   public Long getId() {
      return id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public Long getClaimId() {
      return claimId;
   }

   public void setClaimId(Long claimId) {
      this.claimId = claimId;
   }

   public String getClientId() {
      return clientId;
   }

   public void setClientId(String clientId) {
      this.clientId = clientId;
   }

   public String getOriginalName() {
      return originalName;
   }

   public void setOriginalName(String originalName) {
      this.originalName = originalName;
   }

   public String getExtension() {
      return extension;
   }

   public void setExtension(String extension) {
      this.extension = extension;
   }

   public String getMimeType() {
      return mimeType;
   }

   public void setMimeType(String mimeType) {
      this.mimeType = mimeType;
   }

   public boolean isDeleted() {
      return deleted;
   }

   public void setDeleted(boolean deleted) {
      this.deleted = deleted;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      ClaimImageProofBean that = (ClaimImageProofBean) o;
      return id == that.id;
   }

   @Override
   public int hashCode() {
      return Objects.hash(id);
   }

   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("ListingFileProofBean [id=");
      builder.append(id);
      builder.append(", originalName=");
      builder.append(originalName);
      builder.append("]");
      return builder.toString();
   }
}
