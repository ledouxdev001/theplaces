package com.hogo.places.srvc.core.listing.social;

import java.util.List;

public interface ListingSocialService {
   ListingSocialBean create(Long listingId, Long ownerId, AddListingSocialRequest socialRequest);

   void update(Long listingId, Long ownerId, List<AddListingSocialRequest> addSocialsRequest);
}
