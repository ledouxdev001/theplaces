package com.hogo.places.srvc.core.listing.openhour;

import java.util.List;

public class EditListingOpenHourRequest {
   private boolean allTimeOpened;
   private List<ListingOpenHoursRequest> openHours;

   public boolean isAllTimeOpened() {
      return allTimeOpened;
   }
   public void setAllTimeOpened(boolean allTimeOpened) {
      this.allTimeOpened = allTimeOpened;
   }
   public List<ListingOpenHoursRequest> getOpenHours() {
      return openHours;
   }
   public void setOpenHours(List<ListingOpenHoursRequest> openHours) {
      this.openHours = openHours;
   }
}
