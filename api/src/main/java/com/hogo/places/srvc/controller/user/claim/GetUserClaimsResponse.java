package com.hogo.places.srvc.controller.user.claim;

import com.hogo.places.srvc.core.listing.claim.UserClaimTo;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GetUserClaimsResponse {
   private List<UserClaimTo> myClaims;
}
