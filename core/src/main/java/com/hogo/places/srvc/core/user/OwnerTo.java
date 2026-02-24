package com.hogo.places.srvc.core.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OwnerTo {

   private Long id;
   private String firstName;
   private String lastName;
}
