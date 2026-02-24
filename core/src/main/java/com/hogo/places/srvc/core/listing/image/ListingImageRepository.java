package com.hogo.places.srvc.core.listing.image;


import java.util.List;
import java.util.Optional;

public interface ListingImageRepository {
   Optional<ListingImageBean> findById(Long imageId);
   Optional<ListingImageBean> findDefaultImage(Long listingId);
   Optional<ListingImageBean> findByListingIdAndId(Long listingId, Long id);
   Optional<ListingImageBean> findByClientId(String clientId);
   ListingImageBean save(ListingImageBean listingImageBean);

   List<ListingGalleryImage> getGalleryImages(Long listingId);
   List<ListingImageBean> findAllImagesFilterByImageId(Long listingId, Long imageId);
}