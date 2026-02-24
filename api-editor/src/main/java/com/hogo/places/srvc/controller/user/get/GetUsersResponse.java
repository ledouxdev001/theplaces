package com.hogo.places.srvc.controller.user.get;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetUsersResponse {
   List<UserDto> users;
   private int currentPage;
   private Long totalItems;
   private int totalPages;
}
