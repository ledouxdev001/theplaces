package com.hogo.places.srvc.controller.abuse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateListingAbuseRequest {
   @NotEmpty
   @Pattern(regexp = "^[a-zA-Z0-9\\sàÀéÉèÈù':,.-]*$", flags = Pattern.Flag.CANON_EQ, message = "should be alphanumeric")
   @Length(min = 2, max = 500, message = "Length should be between 2 and 500")
   private String message;
}
