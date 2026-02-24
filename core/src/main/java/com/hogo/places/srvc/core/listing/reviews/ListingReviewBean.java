package com.hogo.places.srvc.core.listing.reviews;

import com.hogo.places.srvc.core.listing.BaseBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
@Entity(name = "listing_reviews")
@Table(name = "listing_reviews")
public class ListingReviewBean extends BaseBean {
   @Id
   @SequenceGenerator(name = "listing_reviews_id_sequence", sequenceName = "listing_reviews_id_sequence", allocationSize = 1)
   @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "listing_reviews_id_sequence")
   private Long id;

   @Column(name = "listing_id")
   private Long listingId;

   private String message;

   private  int rating;

   @Column(name = "author_id")
   private Long authorId;

   @Column(name = "parent_id")
   private Long parentId;

   @Column(name = "user_local_date_time_creation")
   private LocalDateTime userLocalDateTimeCreation;

   private boolean deleted;

   @Column(nullable = false)
   @Enumerated(EnumType.STRING)
   private ListingReviewStatus status;
}
