package com.hogo.places.srvc.persistence.jpa.listing.claim;

import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofBean;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaClaimImageProofRepository extends JpaRepository<ClaimImageProofBean, Long>, ClaimImageProofRepository {
}
