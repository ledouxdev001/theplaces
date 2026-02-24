package com.hogo.places.srvc.core.listing.claim.proof;

import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;

import java.io.InputStream;
import java.util.Optional;

public interface ClaimImageProofService {
   Optional<ClaimImageProofBean> findByClaimIdAndFileId(Long claimId, Long imageId);
   ClaimImageProofBean create(Long claimId, String clientId, FileDescriptor fileDescriptor);
   void store(Long claimId, InputStream inputStream, String filename);
   ImageResource get(Long claimId, String filename, String originalName, String mimeType);
   void delete(Long claimId, Long imageId);
}
