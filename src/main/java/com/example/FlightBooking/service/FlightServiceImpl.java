package com.example.FlightBooking.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FlightBooking.dto.FlightDto;
import com.example.FlightBooking.entity.Flight;
import com.example.FlightBooking.repository.FlightRepository;

@Service
public class FlightServiceImpl implements FlightService {
//post or put in service then we use dto
	
	@Autowired
	private FlightRepository flightRepository;
	
	public static Flight flightDtoToEntity(FlightDto flightDto) {
		Flight flight=new Flight(); 
		flight.setFlightNumber(flightDto.getFlightNumber());
		flight.setAirline(flightDto.getAirline());
		flight.setArrivalTime(flightDto.getArrivalTime());
		flight.setArrivalCity(flightDto.getArrivalCity());
		flight.setDepartureCity(flightDto.getDepartureCity());
		flight.setDepartureTime(flightDto.getDepartureTime());
		flight.setSeatCapacity(flightDto.getSeatCapacity());
		return flight;
	}
	public static FlightDto entityToFlightDto(Flight flight) {
		FlightDto flightDto=new FlightDto(); 
		flightDto.setFlightNumber(flight.getFlightNumber());
		flightDto.setAirline(flight.getAirline());
		flightDto.setArrivalTime(flight.getArrivalTime());
		flightDto.setArrivalCity(flight.getArrivalCity());
		flightDto.setDepartureCity(flight.getDepartureCity());
		flightDto.setDepartureTime(flight.getDepartureTime());
		flightDto.setSeatCapacity(flight.getSeatCapacity());
		return flightDto;
	}

	@Override
	
	public FlightDto create(FlightDto flightDto) {
		System.out.println("Service Flight DTO Object: " + flightDto);
		
		Flight flight=flightDtoToEntity(flightDto);
		
		System.out.println("Service Flight Object: " + flight);
		
		Flight flightSaved=flightRepository.save(flight);
		
		flightDto=entityToFlightDto(flightSaved);
		return flightDto;
	}

	@Override
	public FlightDto updateFlight(Long id, FlightDto flightDto) {
	    Flight existingFlight = flightRepository.findById(id).orElse(null);
	    if (existingFlight != null) {
	        // Update fields manually instead of replacing the object
	        existingFlight.setFlightNumber(flightDto.getFlightNumber());
	        existingFlight.setAirline(flightDto.getAirline());
	        existingFlight.setArrivalTime(flightDto.getArrivalTime());
	        existingFlight.setArrivalCity(flightDto.getArrivalCity());
	        existingFlight.setDepartureCity(flightDto.getDepartureCity());
	        existingFlight.setDepartureTime(flightDto.getDepartureTime());
	        existingFlight.setSeatCapacity(flightDto.getSeatCapacity());

	        Flight flightSaved = flightRepository.save(existingFlight);
	        return entityToFlightDto(flightSaved);
	    } else {
	        return null;
	    }
	}


	@Override
	public FlightDto searchById(Long id) {
		Flight exsitsingFlight=flightRepository.findById(id).orElse(null);
		FlightDto flightDto=entityToFlightDto(exsitsingFlight);
		return flightDto;
		
	}

	@Override
	public void deleteFlight(Long id) {
		flightRepository.deleteById(id);
	}

	@Override
	public List<FlightDto> getAll() {
		List<Flight> flights = flightRepository.findAll();
        List<FlightDto> flightDtos = new ArrayList<>();
        for (Flight flight : flights) {
            flightDtos.add(entityToFlightDto(flight));
        }
        return flightDtos;
    }	
}
