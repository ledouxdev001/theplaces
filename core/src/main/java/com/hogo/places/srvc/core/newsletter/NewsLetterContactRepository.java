package com.hogo.places.srvc.core.newsletter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface NewsLetterContactRepository {
   NewsLetterContactBean save(NewsLetterContactBean newsLetterContactBean);
   List<NewsLetterContactBean> findAll();
   Optional<NewsLetterContactBean> findByEmail(String email);
   Optional<NewsLetterContactBean> findById(Long id);
   Page<NewsLetterContactBean> search(Boolean confirmed, Pageable pageable);
}
