package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.core.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/users/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class DisableUserController {
   private UserService userService;

   public DisableUserController(UserService userService) {
      this.userService = userService;
   }

   @PutMapping("/disable")
   @ResponseStatus(HttpStatus.ACCEPTED)
   void disable(@PathVariable("userId") Long userId){ userService.disable(userId);}
}
