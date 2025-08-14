package com.example.FlightBooking.dto;

import java.time.LocalDateTime;

import jakarta.persistence.Column;

public class FlightDto {
	
	private String flightNumber ;
	@Column(nullable = false)
	private String airline;
	@Column(nullable = false)
	private String departureCity ;
	@Column(nullable = false)
	private String arrivalCity ;
	@Column(nullable = false)
	private LocalDateTime departureTime;
	@Column(nullable = false)
	private LocalDateTime arrivalTime;
	@Column(nullable = false)
	private Integer seatCapacity;
	
	public String getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}
	public String getAirline() {
		return airline;
	}
	public void setAirline(String airline) {
		this.airline = airline;
	}
	public String getDepartureCity() {
		return departureCity;
	}
	public void setDepartureCity(String departureCity) {
		this.departureCity = departureCity;
	}
	public String getArrivalCity() {
		return arrivalCity;
	}
	public void setArrivalCity(String arrivalCity) {
		this.arrivalCity = arrivalCity;
	}
	public LocalDateTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}
	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	public Integer getSeatCapacity() {
		return seatCapacity;
	}
	public void setSeatCapacity(Integer seatCapacity) {
		this.seatCapacity = seatCapacity;
	}
	public FlightDto(String flightNumber, String airline, String departureCity, String arrivalCity,
			LocalDateTime departureTime, LocalDateTime arrivalTime, Integer seatCapacity) {
		super();
		this.flightNumber = flightNumber;
		this.airline = airline;
		this.departureCity = departureCity;
		this.arrivalCity = arrivalCity;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.seatCapacity = seatCapacity;
	}
	
	public FlightDto() {
		super();
	}
	@Override
	public String toString() {
		return "FlightDto [flightNumber=" + flightNumber + ", airline=" + airline + ", departureCity=" + departureCity
				+ ", arrivalCity=" + arrivalCity + ", departureTime=" + departureTime + ", arrivalTime=" + arrivalTime
				+ ", seatCapacity=" + seatCapacity + "]";
	}
	
	
}
