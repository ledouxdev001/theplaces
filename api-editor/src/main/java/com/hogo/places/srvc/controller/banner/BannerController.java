package com.hogo.places.srvc.controller.banner;

import com.hogo.places.srvc.core.configuration.banner.AddBannerImageRequest;
import com.hogo.places.srvc.core.configuration.banner.AddBannerRequest;
import com.hogo.places.srvc.core.configuration.banner.BannerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/v1/banners", produces = MediaType.APPLICATION_JSON_VALUE)
public class BannerController {

   private final BannerService bannerService;

   public BannerController(BannerService bannerService) {
      this.bannerService = bannerService;
   }

   @PostMapping(path = "")
   @ResponseStatus(code = HttpStatus.CREATED)
   public void save(@Validated @RequestBody List<BannerRequest> bannerRequests){
      List<AddBannerRequest> requests = bannerRequests.stream()
              .map(bannerRequest -> AddBannerRequest.builder()
                      .id(bannerRequest.getId())
                      .name(bannerRequest.getName())
                      .section(bannerRequest.getSection())
                      .displayOrder(bannerRequest.getDisplayOrder())
                      .type(bannerRequest.getType())
                      .enabled(bannerRequest.isEnabled())
                      .deleted(bannerRequest.isDeleted())
                      .images(bannerRequest.getImages().stream()
                              .map(bannerImageRequest -> AddBannerImageRequest.builder()
                                      .id(bannerImageRequest.getId())
                                      .clientId(bannerImageRequest.getClientId())
                                      .originalName(bannerImageRequest.getOriginalName())
                                      .extension(bannerImageRequest.getExtension())
                                      .mimeType(bannerImageRequest.getMimeType())
                                      .enabled(bannerImageRequest.isEnabled())
                                      .defaultImage(bannerImageRequest.isDefaultImage())
                                      .deleted(bannerImageRequest.isDeleted())
                                      .build())
                              .collect(Collectors.toList()))
                      .build())
              .collect(Collectors.toList());

      bannerService.save(requests);
   }
}
