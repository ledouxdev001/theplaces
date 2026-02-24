package com.hogo.places.srvc.persistence.jpa.listing.social;

import com.hogo.places.srvc.core.listing.social.ListingSocialBean;
import com.hogo.places.srvc.core.listing.social.ListingSocialRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaListingSocialRepository extends JpaRepository<ListingSocialBean, Long>, ListingSocialRepository {
}
