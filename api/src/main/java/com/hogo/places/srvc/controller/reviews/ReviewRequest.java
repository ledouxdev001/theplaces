package com.hogo.places.srvc.controller.reviews;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReviewRequest {
   private int rating;
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈÉé:,.-?!]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   private String message;
   private LocalDateTime createdAt;
   private Long parentId;
}
