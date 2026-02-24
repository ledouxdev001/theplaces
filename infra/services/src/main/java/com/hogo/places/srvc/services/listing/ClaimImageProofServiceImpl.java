package com.hogo.places.srvc.services.listing;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.listing.claim.ListingClaimBean;
import com.hogo.places.srvc.core.listing.claim.ListingClaimRepository;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofBean;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofRepository;
import com.hogo.places.srvc.core.listing.claim.proof.ClaimImageProofService;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.Optional;

@Service
public class ClaimImageProofServiceImpl implements ClaimImageProofService {
   public static final String CLAIM_FILES_PROOF_ROOT_PATH = "claim.files.root-path";
   private final ClaimImageProofRepository claimImageProofRepository;
   private final SystemPropertyRepository systemPropertyRepository;
   private final ListingClaimRepository listingClaimRepository;
   private final FileService fileService;

   public ClaimImageProofServiceImpl(ClaimImageProofRepository claimImageProofRepository,
                                     SystemPropertyRepository systemPropertyRepository,
                                     ListingClaimRepository listingClaimRepository, FileService fileService) {
      this.claimImageProofRepository = claimImageProofRepository;
      this.systemPropertyRepository = systemPropertyRepository;
      this.listingClaimRepository = listingClaimRepository;
      this.fileService = fileService;
   }

   @Override
   public Optional<ClaimImageProofBean> findByClaimIdAndFileId(Long claimId, Long imageId) {
      return claimImageProofRepository.findByClaimIdAndId(claimId, imageId);
   }

   @Transactional
   @Override
   public ClaimImageProofBean create(Long claimId, String clientId, FileDescriptor fileDescriptor) {
      ListingClaimBean listingClaimBean = listingClaimRepository.findById(claimId).orElse(null);
      if(listingClaimBean == null) {
         throw new ResourceNotFound("ListingClaimBean with id >>> (" + claimId + ") <<< not found");
      }

      ClaimImageProofBean claimFileProofBean;
      Optional<ClaimImageProofBean> optionalByClientId = claimImageProofRepository.findByClientId(clientId);
      if(optionalByClientId.isPresent()) {
         return optionalByClientId.get();
      }else {
         Optional<ClaimImageProofBean> optionalByClaimId = claimImageProofRepository.findByClaimIdAndDeletedIsFalse(claimId);
         if (optionalByClaimId.isPresent()) {
            claimFileProofBean = optionalByClaimId.get();
            claimFileProofBean.setDeleted(true);
            claimImageProofRepository.save(claimFileProofBean);
         }

         claimFileProofBean = new ClaimImageProofBean();
         claimFileProofBean.setClaimId(claimId);
         claimFileProofBean.setClientId(clientId);
         claimFileProofBean.setOriginalName(fileDescriptor.getOriginalFilename());
         claimFileProofBean.setExtension(fileDescriptor.getExtension());
         claimFileProofBean.setMimeType(fileDescriptor.getMimeType());
         claimFileProofBean = claimImageProofRepository.save(claimFileProofBean);
      }
      return claimFileProofBean;
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public void store(Long claimId, InputStream inputStream, String filename) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(CLAIM_FILES_PROOF_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property 'home.path.claim.root-path' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      fileService.store(domainRoot, claimId.toString(), inputStream, filename);
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long claimId, String filename, String originalName, String mimeType) {
      Resource resource;

      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(CLAIM_FILES_PROOF_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + CLAIM_FILES_PROOF_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      resource = fileService.getResource(domainRoot, claimId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Override
   @Transactional
   public void delete(Long claimId, Long fileId) {
      ClaimImageProofBean claimImageProofBean = claimImageProofRepository.findByClaimIdAndId(claimId, fileId)
              .orElseThrow(() ->
                      new ResourceNotFound("image not found: l -> "+ claimId +", i->"+ fileId));
      claimImageProofBean.setDeleted(true);
      claimImageProofRepository.save(claimImageProofBean);
   }
}
