package com.hogo.places.srvc.controller.newsletter;
import com.hogo.places.srvc.core.newsletter.NewsLetterContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/newsletters/{newsletterId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class DeleteInfoLetterController {
   private NewsLetterContactService newsLetterContactService;

   public DeleteInfoLetterController(NewsLetterContactService newsLetterContactService) {
      this.newsLetterContactService = newsLetterContactService;
   }

   @DeleteMapping(path = "")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable("newsletterId") Long newsletterId){
      newsLetterContactService.delete(newsletterId);
   }
}
