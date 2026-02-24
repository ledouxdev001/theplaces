package com.hogo.places.srvc.controller.listings.reviews;

import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/v1/listings/{id}/reviews", produces = MediaType.APPLICATION_JSON_VALUE)
public class GetListingReviewController {
   private final ListingReviewService listingReviewService;
   private final UserService userService;

   public GetListingReviewController(ListingReviewService listingReviewService, UserService userService) {
      this.listingReviewService = listingReviewService;
      this.userService = userService;
   }

   @GetMapping("")
   @ResponseStatus(code = HttpStatus.OK)
   public GetListingReviewResponse get(@PathVariable(name = "id") Long listingId) {
      
      List<ListingReviewDto> reviews = new ArrayList<>();
      List<ListingReviewBean> reviewBeanList = listingReviewService.getAllReviews(listingId);
      Map<Long, List<ListingReviewDto>> parents = new HashMap<>();

      reviewBeanList.forEach(r -> {
         ListingReviewDto listingReviewDto = buildListingReviewDto(r);

         Long parentId = r.getParentId();
         if(parentId == null) {
            reviews.add(listingReviewDto);
         } else {
            List<ListingReviewDto> children = parents.get(parentId);
            if(children == null) {
               children = new ArrayList<>();
               parents.put(parentId, children);
            }
            children.add(listingReviewDto);
         }
      });

      reviews.forEach(review ->  {
         review.setComments(parents.get(review.getId()));
         if(review.getComments() != null) {
            review.getComments().forEach(c -> c.setComments(
                    parents.get(c.getId())
            ));
         }
      });

      return GetListingReviewResponse.builder()
              .reviews(reviews)
              .build();
   }

   private ListingReviewDto buildListingReviewDto(ListingReviewBean r) {
      UserBean userBean = userService.findById(r.getAuthorId()).get();
      return ListingReviewDto.builder()
              .id(r.getId())
              .rating(r.getRating())
              .message(r.getMessage())
              .hasRating(r.getRating() != 0 ? true : false)
              .createdAt(r.getCreationDate())
              .fullName(userBean.getFirstName() + ' ' + userBean.getLastName())
              .status(r.getStatus())
              .build();
   }
}
