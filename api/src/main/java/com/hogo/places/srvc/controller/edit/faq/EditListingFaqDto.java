package com.hogo.places.srvc.controller.edit.faq;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EditListingFaqDto {
   private Long id;
   private List<EditListingFaqDescriptionDto> descriptions;
}
