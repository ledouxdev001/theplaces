package com.hogo.places.srvc.controller.reviews;

import com.hogo.places.srvc.core.listing.reviews.ListingReviewStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ListingReviewDto {
   private Long id;
   private String message;
   private int rating;
   private String fullName;
   private String userProfileImage;
   private boolean owner;
   private boolean hasRating;
   private LocalDateTime createdAt;
   private LocalDateTime lastModified;
   private List<ListingReviewDto> comments;
   private ListingReviewStatus status;
}
