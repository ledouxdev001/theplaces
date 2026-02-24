package com.hogo.places.srvc.controller.create.social;

import com.hogo.places.srvc.controller.create.ValidSocialMedia;
import com.hogo.places.srvc.controller.create.ValidMediaIdValue;
import com.hogo.places.srvc.controller.create.ValidMediaUrl;

@ValidMediaIdValue
@ValidSocialMedia
@ValidMediaUrl
public class ListingSocialRequest {
   private String mediaId;
   private String url;


   public String getMediaId() {
      return mediaId;
   }

   public void setMediaId(String mediaId) {
      this.mediaId = mediaId;
   }

   public String getUrl() {
      return url;
   }

   public void setUrl(String url) {
      this.url = url;
   }
}
