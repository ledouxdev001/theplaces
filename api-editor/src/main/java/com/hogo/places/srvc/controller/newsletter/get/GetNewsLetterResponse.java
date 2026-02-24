package com.hogo.places.srvc.controller.newsletter.get;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GetNewsLetterResponse {
   private List<NewsLetterDto> newsletters;
   private Long totalItems;
   private int totalPages;
   private int currentPage;
}
