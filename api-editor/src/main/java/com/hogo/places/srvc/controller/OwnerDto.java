package com.hogo.places.srvc.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OwnerDto {

   private String id;
   private String firstName;
   private String lastName;
}
