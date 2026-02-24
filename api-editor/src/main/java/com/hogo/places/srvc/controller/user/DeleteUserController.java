package com.hogo.places.srvc.controller.user;

import com.hogo.places.srvc.core.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/users/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class DeleteUserController {
   private UserService userService;

   public DeleteUserController(UserService userService) {
      this.userService = userService;
   }

   @DeleteMapping("")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   void delete(@PathVariable("userId") Long userId){ userService.delete(userId);}
}
