package com.hogo.places.srvc.controller.user.abuse;

import com.hogo.places.srvc.core.listing.abuse.UserAbuseTo;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GetUserAbusesResponse {
   private List<UserAbuseTo> myAbuses;
}
