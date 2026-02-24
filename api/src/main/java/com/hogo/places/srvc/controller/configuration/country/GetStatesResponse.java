package com.hogo.places.srvc.controller.configuration.country;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetStatesResponse {
   List<StateDto> states;
}
