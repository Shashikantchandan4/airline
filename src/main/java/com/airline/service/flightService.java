package com.airline.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import org.springframework.stereotype.Service;

import com.airline.model.FlightRequest;
import com.airline.model.FlightResponse;

@Service
public class flightService {

	public FlightResponse calculateArrival(FlightRequest flightRequest) {
		// TODO Auto-generated method stub
		ZonedDateTime departureDateTime = ZonedDateTime.of(flightRequest.getDepartureTime(), 
				ZoneId.of(flightRequest.getDepartureAirport()));
		
		ZonedDateTime arrivalDateTime = departureDateTime.plusMinutes(flightRequest.getDurationMinutes());
		ZonedDateTime arrivalInDestinationZone = arrivalDateTime.withZoneSameInstant(ZoneId.of(flightRequest.getDestinationAirport()));
		
		return new FlightResponse(arrivalInDestinationZone);
	}

}
