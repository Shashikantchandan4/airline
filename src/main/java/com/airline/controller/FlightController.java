package com.airline.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.airline.model.FlightRequest;
import com.airline.model.FlightResponse;
import com.airline.service.flightService;

@RestController
@RequestMapping("/api/flights")
public class FlightController {
	
	@Autowired
	private flightService flightService;
	
	@PostMapping(value = "/arrival-time", produces = MediaType.APPLICATION_JSON_VALUE ,consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<FlightResponse> getArrivalTime(@RequestBody FlightRequest flightRequest) {
		
		FlightResponse response = flightService.calculateArrival(flightRequest);
		
		
		return 	ResponseEntity.ok(response);
		
	}	

}
