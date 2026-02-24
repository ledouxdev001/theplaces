package com.hogo.places.srvc.controller.listings.Dto;

import com.hogo.places.srvc.core.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingDescriptionDto {
   private Language language;
   private String title;
   private String description;
   private String tagLine;
   private List<String> tags;
}
