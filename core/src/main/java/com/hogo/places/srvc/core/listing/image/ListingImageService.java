package com.hogo.places.srvc.core.listing.image;

import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public interface ListingImageService {
   Optional<ListingImageBean> findDefaultImage(Long listingId);
   Optional<ListingImageBean> findByListingIdAndImageId(Long listingId, Long imageId);
   ListingImageBean create(Long listingId, String clientId, FileDescriptor fileDescriptor, Long ownerId);
   void store(Long listingId, InputStream inputStream, String filename);

   ImageResource get(Long listingId, String filename, String originalName, String mimeType);

   ImageResource getDefaultImage();

   List<ListingGalleryImage> getGalleryImages(Long listingId);
   ListingImageBean setAsDefault(Long listingId, Long imageId);
   void delete(Long listingId, Long imageId);
}