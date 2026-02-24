package com.hogo.places.srvc.controller.social;

import com.hogo.places.srvc.core.configuration.social.AddSocialMediaRequest;
import com.hogo.places.srvc.core.configuration.social.SocialMediaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/socials", produces = MediaType.APPLICATION_JSON_VALUE)
public class SocialMediaController {

   private final SocialMediaService socialMediaService;

   public SocialMediaController(SocialMediaService socialMediaService) {
      this.socialMediaService = socialMediaService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void save(@RequestBody List<SocialMediaRequest> requests){
      List<AddSocialMediaRequest> socials = requests.stream()
              .map(request -> AddSocialMediaRequest.builder()
                      .socialMediaType(request.getType())
                      .icon(request.getIcon())
                      .visible(request.isVisible())
                      .build())
              .collect(Collectors.toList());

      socialMediaService.save(socials);
   }
}

