package com.hogo.places.srvc.services.newslettercontact;

import com.hogo.places.srvc.core.HashException;
import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.contactus.ContactUsBean;
import com.hogo.places.srvc.core.newsletter.AddNewsLetterContactRequest;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactRepository;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class NewsLetterContactServiceImpl implements NewsLetterContactService {
   private NewsLetterContactRepository newsLetterContactRepository;

   public NewsLetterContactServiceImpl(NewsLetterContactRepository newsLetterContactRepository) {
      this.newsLetterContactRepository = newsLetterContactRepository;
   }


   @Override
   public NewsLetterContactBean createNewsLetterContact(AddNewsLetterContactRequest addNewsLetterContactRequest){
      Optional<NewsLetterContactBean> optionalNewsLetterContactBean = newsLetterContactRepository
              .findByEmail(addNewsLetterContactRequest.getEmailAddress().toLowerCase());

      if(!optionalNewsLetterContactBean.isPresent()) {
         NewsLetterContactBean newsLetterContactBean = new NewsLetterContactBean();
         newsLetterContactBean.setEmailAddress(addNewsLetterContactRequest.getEmailAddress());
         newsLetterContactBean.setLanguage(addNewsLetterContactRequest.getLanguage());
         newsLetterContactBean.setHttpReferer(addNewsLetterContactRequest.getHttpReferer());
         newsLetterContactBean.setHash(hashToken(addNewsLetterContactRequest.getEmailAddress()));
         newsLetterContactRepository.save(newsLetterContactBean);
         return newsLetterContactBean;
      }else {
         NewsLetterContactBean newsLetterContactBean = optionalNewsLetterContactBean.get();
         if(newsLetterContactBean.isDeleted()){
            newsLetterContactBean.setHttpReferer(addNewsLetterContactRequest.getHttpReferer());
            newsLetterContactBean.setLanguage(addNewsLetterContactRequest.getLanguage());
            newsLetterContactBean.setDeleted(false);
            newsLetterContactBean.setConfirmed(false);
            newsLetterContactBean.setConfirmedDate(null);
            return newsLetterContactRepository.save(newsLetterContactBean);
         }else{
            return newsLetterContactBean;
         }
      }
   }

   @Override
   public NewsLetterContactBean getInfoLetter(Long newsletterId) {
      return newsLetterContactRepository.findById(newsletterId).orElse(null);
   }

   @Override
   public String hashToken(String emailAddress){
      String shaAlgorithm = "SHA-512";
      MessageDigest digest = null;
      try {
         digest = MessageDigest.getInstance(shaAlgorithm);
      } catch (NoSuchAlgorithmException var4) {
         throw new HashException("Unable to hash with algo => " + shaAlgorithm, var4);
      }
      byte[] hash = digest.digest(emailAddress.getBytes(StandardCharsets.UTF_8));
      return bytesToHex(hash);
   }

   @Override
   public NewsLetterContactBean confirmed(Long newsletterId) {
      Optional<NewsLetterContactBean> optional = newsLetterContactRepository.findById(newsletterId);
      if(optional.isEmpty()){
         throw new ResourceNotFound("NewsLtterContactBean with id >>>( "+newsletterId+" )<<< not found.");
      }
      NewsLetterContactBean newsLetterContactBean = optional.get();
      newsLetterContactBean.setConfirmed(true);
      newsLetterContactBean.setConfirmedDate(LocalDateTime.now());
      return newsLetterContactRepository.save(newsLetterContactBean);
   }

   @Override
   public void delete(Long newsletterId) {
      Optional<NewsLetterContactBean> optional = newsLetterContactRepository.findById(newsletterId);
      if(optional.isEmpty()){
         throw new ResourceNotFound("NewsLtterContactBean with id >>>( "+newsletterId+" )<<< not found.");
      }

      NewsLetterContactBean newsLetterContactBean = optional.get();
      newsLetterContactBean.setDeleted(true);
      newsLetterContactRepository.save(newsLetterContactBean);
   }

   @Override
   public Page<NewsLetterContactBean> search(Boolean confirmed, Pageable pageable) {
      return newsLetterContactRepository.search(confirmed, pageable);
   }

   private String bytesToHex(byte[] hash) {
      StringBuilder hexString = new StringBuilder(2 * hash.length);
      for(int i = 0; i < hash.length; ++i) {
         String hex = Integer.toHexString(255 & hash[i]);
         if (hex.length() == 1) {
            hexString.append('0');
         }
         hexString.append(hex);
      }
      return hexString.toString();
   }
}
