package com.hogo.places.srvc.controller.reviews;

import com.hogo.places.srvc.controller.AbstractController;
import com.hogo.places.srvc.controller.user.SessionComponent;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewBean;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewService;
import com.hogo.places.srvc.core.listing.reviews.ListingReviewStatus;
import com.hogo.places.srvc.core.user.UserBean;
import com.hogo.places.srvc.core.user.UserService;
import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/v1/listings/{id}/reviews", produces = MediaType.APPLICATION_JSON_VALUE)
public class ReviewController extends AbstractController {
   private ListingReviewService listingReviewService;
   private SessionComponent sessionComponent;
   private UserService userService;
   private UserImageService userImageService;

   public ReviewController(ListingReviewService listingReviewService, SessionComponent sessionComponent,
                           UserService userService, UserImageService userImageService) {
      this.listingReviewService = listingReviewService;
      this.userImageService = userImageService;
      ;
      this.sessionComponent = sessionComponent;
      this.userService = userService;
   }

   @GetMapping("")
   @ResponseStatus(code = HttpStatus.OK)
   public GetListingReviewResponse get(@PathVariable(name = "id") Long listingId) {
      String userId = sessionComponent.getUser();
      List<ListingReviewDto> reviews = new ArrayList<>();
      if(userId != null) {
         List<ListingReviewBean> reviewBeanList = listingReviewService.getAllReviews(listingId);
         Map<Long, List<ListingReviewDto>> parents = new HashMap<>();

         Long connectedUserId = Long.parseLong(userId);

         reviewBeanList.forEach(r -> {
            ListingReviewDto listingReviewDto = buildListingReviewDto(r, connectedUserId);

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
      }
      return GetListingReviewResponse.builder()
              .reviews(reviews)
              .build();
   }

   @PostMapping("")
   @ResponseStatus(code = HttpStatus.CREATED)
   public CreateListingReviewResponse create(@Validated @RequestBody ReviewRequest reviewRequest,
                                 @PathVariable(name = "id") Long listingId) {
      String userId = sessionComponent.getUser();
      CreateListingReviewResponse createListingReviewResponse = new CreateListingReviewResponse();
      if(userId != null) {
         Long parentId = reviewRequest.getParentId();
         ListingReviewBean listingReviewBean = listingReviewService.createReview(reviewRequest.getRating(),
                                                reviewRequest.getMessage(), Long.parseLong(userId) , listingId,
                                                reviewRequest.getCreatedAt(), parentId);
         createListingReviewResponse.setId(listingReviewBean.getId());
      }
      return createListingReviewResponse;
   }

   @DeleteMapping("/{reviewId}")
   @ResponseStatus(code = HttpStatus.NO_CONTENT)
   public void delete(@PathVariable(name = "reviewId") Long reviewId) {
      String userId = sessionComponent.getUser();
      if(userId != null) {
         listingReviewService.removeReview(reviewId);
      }
   }

   private ListingReviewDto buildListingReviewDto(ListingReviewBean r, Long connectedUserId) {
      UserBean userBean = userService.findById(r.getAuthorId()).get();
      UserImageBean userImageBean = userImageService.findProfilePicture(userBean.getId());
      return ListingReviewDto.builder()
              .id(r.getId())
              .rating(r.getRating())
              .message(r.getStatus() == ListingReviewStatus.HIDDEN ? null : r.getMessage())
              .hasRating(r.getRating() != 0 ? true : false)
              .createdAt(r.getCreationDate())
              .fullName(userBean.getFirstName() + ' ' + userBean.getLastName())
              .userProfileImage(userImageBean == null ? null : buildProfileImage(userImageBean.getUserId(), userImageBean.getId()))
              .owner(connectedUserId != null && connectedUserId == r.getAuthorId() ? true : false)
              .status(r.getStatus())
              .build();
   }
}