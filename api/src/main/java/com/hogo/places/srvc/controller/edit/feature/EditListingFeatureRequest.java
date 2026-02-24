package com.hogo.places.srvc.controller.edit.feature;

import javax.validation.constraints.Pattern;
import java.util.List;

public class EditListingFeatureRequest {
   List<@Pattern(regexp = "^[a-zA-Z0-9_]{2,19}$", flags = Pattern.Flag.CANON_EQ,
           message = "At least one featureId is invalid") String> featureIds;

   public List<String> getFeatureIds() {
      return featureIds;
   }

   public void setFeatureIds(List<String> featureIds) {
      this.featureIds = featureIds;
   }
}
