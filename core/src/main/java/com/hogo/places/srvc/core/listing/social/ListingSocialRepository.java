package com.hogo.places.srvc.core.listing.social;

import java.util.List;
import java.util.Optional;

public interface ListingSocialRepository {
   ListingSocialBean save(ListingSocialBean listingSocialBean);
   List<ListingSocialBean> findByListingId(Long id);
   Optional<ListingSocialBean> findById(Long id);
   void deleteById(Long id);
}
