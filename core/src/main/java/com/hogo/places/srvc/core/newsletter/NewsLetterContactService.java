package com.hogo.places.srvc.core.newsletter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NewsLetterContactService {
   NewsLetterContactBean createNewsLetterContact(AddNewsLetterContactRequest addNewsLetterContactRequest);
   String hashToken(String emailAddress);
   NewsLetterContactBean confirmed(Long newsletterId);
   void delete(Long newsletterId);
   Page<NewsLetterContactBean> search(Boolean confirmed, Pageable pageable);
   NewsLetterContactBean getInfoLetter(Long newsletterId);
}
