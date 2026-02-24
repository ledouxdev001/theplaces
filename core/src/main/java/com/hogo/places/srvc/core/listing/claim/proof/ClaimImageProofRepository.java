package com.hogo.places.srvc.core.listing.claim.proof;
import java.util.Optional;

public interface ClaimImageProofRepository {
   Optional<ClaimImageProofBean> findById(Long id);
   Optional<ClaimImageProofBean> findByClaimIdAndDeletedIsFalse(Long claimId);
   Optional<ClaimImageProofBean> findByClaimIdAndId(Long claimId, Long id);
   Optional<ClaimImageProofBean> findByClientId(String clientId);
   ClaimImageProofBean save(ClaimImageProofBean claimImageProofBean);
}
