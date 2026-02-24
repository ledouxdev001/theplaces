package com.hogo.places.srvc.controller.edit;

import com.hogo.places.srvc.core.listing.location.UpdateListingLocationRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EditListingRequest {
   private List<UpdateListingLocationRequest> locations;
}

