package com.hogo.places.srvc.services.listing;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.UnAuthorizedResourceAccess;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.listing.ListingBean;
import com.hogo.places.srvc.core.listing.ListingRepository;
import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageRepository;
import com.hogo.places.srvc.core.listing.image.ListingImageService;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;


public class ListingImageServiceImpl implements ListingImageService {
   public static final String LISTING_FILES_ROOT_PATH = "listing.files.root-path";
   private final ListingImageRepository listingImageRepository;
   private final SystemPropertyRepository systemPropertyRepository;
   private final ListingRepository listingRepository;
   private final FileService fileService;

   public ListingImageServiceImpl(ListingImageRepository listingImageRepository,
                                  SystemPropertyRepository systemPropertyRepository, ListingRepository listingRepository,
                                  FileService fileService) {
      this.listingImageRepository = listingImageRepository;
      this.systemPropertyRepository = systemPropertyRepository;
      this.listingRepository = listingRepository;
      this.fileService = fileService;
   }

   @Transactional(readOnly = true)
   @Override
   public Optional<ListingImageBean> findDefaultImage(Long listingId) {
      return listingImageRepository.findDefaultImage(listingId);
   }

   @Transactional(readOnly = true)
   @Override
   public Optional<ListingImageBean> findByListingIdAndImageId(Long listingId, Long imageId) {
      return listingImageRepository.findByListingIdAndId(listingId, imageId);
   }

   @Transactional
   @Override
   public ListingImageBean create(Long listingId, String clientId, FileDescriptor fileDescriptor, Long ownerId) {

      ListingBean listingBean = listingRepository.findByIdAndUserId(listingId, ownerId)
              .orElse(null);
      if(listingBean == null) {
         throw new UnAuthorizedResourceAccess(listingId, ownerId);
      }

      ListingImageBean listingImageBean;
      Optional<ListingImageBean> optional = listingImageRepository.findByClientId(clientId);
      if(optional.isPresent()) {
         listingImageBean = optional.get();
      } else {
         listingImageBean = new ListingImageBean();
         listingImageBean.setListingId(listingId);
         listingImageBean.setClientId(clientId);
         listingImageBean.setOriginalName(fileDescriptor.getOriginalFilename());
         listingImageBean.setExtension(fileDescriptor.getExtension());
         listingImageBean.setMimeType(fileDescriptor.getMimeType());
         createAsDefaultImage(listingId, listingImageBean);
         listingImageBean = listingImageRepository.save(listingImageBean);
      }
      return listingImageBean;
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public void store(Long listingId, InputStream inputStream, String filename) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(LISTING_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property 'home.path.listing.root-path' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      fileService.store(domainRoot, listingId.toString(), inputStream, filename);
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long listingId, String filename, String originalName, String mimeType) {
      Resource resource;
      if("p1.jpg".equalsIgnoreCase(originalName)) {
         filename = "p1.jpg";
         resource = new ClassPathResource("static/images/p1.jpg");
      } else {
         Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(LISTING_FILES_ROOT_PATH);
         if(optional.isEmpty()) {
            throw new ImageServiceException("property '" + LISTING_FILES_ROOT_PATH + "' not found");
         }
         String domainRoot = optional.get()
                 .getValue();
         resource = fileService.getResource(domainRoot, listingId.toString(), filename);
      }

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource getDefaultImage() {
      String filename = "p1.jpg";
      Resource resource = new ClassPathResource("static/images/p1.jpg");

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType("image/jpg")
              .build();
   }

   @Override
   public List<ListingGalleryImage> getGalleryImages(Long listingId) {
      return listingImageRepository.getGalleryImages(listingId);
   }

   @Transactional
   @Override
   public ListingImageBean setAsDefault(Long listingId, Long imageId) {
      Optional<ListingImageBean> actualDefaultImage = listingImageRepository.findDefaultImage(listingId);
      if (actualDefaultImage.isPresent()){
         ListingImageBean _actualDefaultImage = actualDefaultImage.get();
         _actualDefaultImage.setDefaultImage(false);
         listingImageRepository.save(_actualDefaultImage);
      }
      ListingImageBean listingImageBean = listingImageRepository.findById(imageId)
              .orElseThrow(() ->
                      new ResourceNotFound("image not found: l -> "+ listingId +", i->"+ imageId));
      listingImageBean.setDefaultImage(true);

      return listingImageRepository.save(listingImageBean);
   }

   @Transactional
   @Override
   public void delete(Long listingId, Long imageId) {
      ListingImageBean listingImageBean = listingImageRepository.findById(imageId)
              .orElseThrow(() ->
                      new ResourceNotFound("image not found: l -> "+ listingId +", i->"+ imageId));

      if (!listingImageBean.isDefaultImage()) {
         listingImageBean.setDeleted(true);
         listingImageRepository.save(listingImageBean);
      } else {
         List<ListingImageBean> listingImageBeans = listingImageRepository.findAllImagesFilterByImageId(listingId, imageId);
         if(!listingImageBeans.isEmpty()) {
            listingImageBean.setDeleted(true);
            listingImageRepository.save(listingImageBean);

            ListingImageBean actualDefaultImage = listingImageBeans.get(0);
            actualDefaultImage.setDefaultImage(true);
            listingImageRepository.save(actualDefaultImage);
         }
      }
   }

   private  void createAsDefaultImage(Long listingId, ListingImageBean listingImageBean){
      Optional<ListingImageBean> optionalDefaultImage = listingImageRepository.findDefaultImage(listingId);
      if(!optionalDefaultImage.isPresent()){
         listingImageBean.setDefaultImage(true);
      }
   }
}