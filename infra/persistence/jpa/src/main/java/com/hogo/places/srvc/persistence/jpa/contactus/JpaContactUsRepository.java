package com.hogo.places.srvc.persistence.jpa.contactus;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.contactus.ContactUsRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaContactUsRepository extends JpaRepository<ContactUsBean, Long>, ContactUsRepository {
}
