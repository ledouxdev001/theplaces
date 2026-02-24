package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.image.ListingGalleryImage;
import com.hogo.places.srvc.core.listing.image.ListingImageBean;
import com.hogo.places.srvc.core.listing.image.ListingImageRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaListingImageRepository extends JpaRepository<ListingImageBean, Long>, ListingImageRepository {
   @Query("SELECT l FROM listing_images l WHERE l.listingId = :listingId and l.defaultImage = true and l.deleted = false")
   Optional<ListingImageBean> findDefaultImage(@Param("listingId") Long listingid);


   @Query("SELECT new com.hogo.places.srvc.core.listing.image.ListingGalleryImage(l.id, l.defaultImage) " +
           "FROM listing_images l WHERE l.listingId = :listingId and l.deleted = false")
   List<ListingGalleryImage> getGalleryImages(@Param("listingId") Long listingId);

   @Query("SELECT l " +
           "FROM listing_images l WHERE l.listingId = :listingId and l.deleted = false and l.id != :imageId")
   List<ListingImageBean> findAllImagesFilterByImageId(@Param("listingId") Long listingId, @Param("imageId") Long imageId);
}