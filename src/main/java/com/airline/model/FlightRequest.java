package com.airline.model;

import java.time.LocalDateTime;


public class FlightRequest {
	private String departureAirport;
	private LocalDateTime departureTime;
	private String destinationAirport;
	private Long durationMinutes;
	public String getDepartureAirport() {
		return departureAirport;
	}
	public void setDepartureAirport(String departureAirport) {
		this.departureAirport = departureAirport;
	}
	public LocalDateTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}
	public String getDestinationAirport() {
		return destinationAirport;
	}
	public void setDestinationAirport(String destinationAirport) {
		this.destinationAirport = destinationAirport;
	}
	public Long getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(Long durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	
	
	
}
