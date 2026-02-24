package com.hogo.places.srvc.controller.user.get;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class GetFullUserDto {
   private Long id;
   private String profileImage;
   private String emailAddress;
   private String password;
   private String firstName;
   private String lastName;
   private String hashPassword;
   private String language;
   private String phoneNumber;
   private boolean enabled;
   private String country;
   private String city;
   private String state;
   List<UserListingsDto> listings;
}
