package com.airline.model;

import java.time.ZonedDateTime;




public class FlightResponse {
	private ZonedDateTime arrivalTime;

	public FlightResponse(ZonedDateTime arrivalTime) {
		super();
		this.arrivalTime = arrivalTime;
	}

	public ZonedDateTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(ZonedDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	
	
	
}
