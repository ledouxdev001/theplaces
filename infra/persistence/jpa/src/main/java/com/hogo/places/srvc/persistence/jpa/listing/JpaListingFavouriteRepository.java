package com.hogo.places.srvc.persistence.jpa.listing;

import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteBean;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteId;
import com.hogo.places.srvc.core.listing.favourite.ListingFavouriteRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingFavouriteRepository extends JpaRepository<ListingFavouriteBean, ListingFavouriteId>,
        ListingFavouriteRepository {

}
