package com.hogo.places.srvc.controller.newsletter.get;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsLetterDto {
   private Long id;
   private String emailAddress;
   private Language language;
   private LocalDateTime creationDate;
   private LocalDateTime confirmedDate;
   private boolean confirmed;
   private String httpReferer;
   private String extra;
}
