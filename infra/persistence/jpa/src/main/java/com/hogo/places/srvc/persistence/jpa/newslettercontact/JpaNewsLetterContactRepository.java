package com.hogo.places.srvc.persistence.jpa.newslettercontact;

import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaNewsLetterContactRepository extends JpaRepository<NewsLetterContactBean, Long>, NewsLetterContactRepository {

   @Query("SELECT nlc " +
           "FROM newsletter_contacts nlc " +
           "WHERE lower(nlc.emailAddress) =:email " +
           "AND nlc.deleted = false")
   Optional<NewsLetterContactBean> findByEmail(@Param("email") String email);

   @Query("SELECT DISTINCT nlc " +
           "FROM newsletter_contacts nlc " +
           "WHERE (:confirmed is null or nlc.confirmed =:confirmed) " +
           "AND nlc.deleted =false")
   Page<NewsLetterContactBean> search(@Param("confirmed") Boolean confirmed, Pageable pageable);
}
