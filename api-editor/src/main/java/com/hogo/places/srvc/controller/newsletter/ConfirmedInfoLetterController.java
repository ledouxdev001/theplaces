package com.hogo.places.srvc.controller.newsletter;

import com.hogo.places.srvc.controller.newsletter.edit.ConfirmedResponse;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactBean;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/newsletters/{newsletterId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class ConfirmedInfoLetterController {
   private NewsLetterContactService newsLetterContactServicee;

   public ConfirmedInfoLetterController(NewsLetterContactService newsLetterContactServicee) {
      this.newsLetterContactServicee = newsLetterContactServicee;
   }

   @PutMapping(path = "")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public ConfirmedResponse confirmed(@PathVariable("newsletterId") Long newsletterId){
      NewsLetterContactBean newsLetterContactBean = newsLetterContactServicee.confirmed(newsletterId);
      ConfirmedResponse response = new ConfirmedResponse();
      response.setId(newsLetterContactBean.getId());
      return response;
   }
}
