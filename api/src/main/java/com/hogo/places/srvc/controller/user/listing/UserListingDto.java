package com.hogo.places.srvc.controller.user.listing;

import com.hogo.places.srvc.core.listing.ListingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserListingDto {
   private Long id;
   private List<String> badges;
   private String title;
   private BigDecimal rating;
   private String image;
   private LocalDateTime publicationDate;
   private ListingStatus status;
}
