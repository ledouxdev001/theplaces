package com.hogo.places.srvc.core.image;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.core.io.Resource;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ImageResource {
   private String filename;
   private String contentType;
   private Resource resource;
}
