package com.example.FlightBooking.service;

import java.util.List;
import com.example.FlightBooking.dto.FlightDto;

public interface FlightService {
    FlightDto create(FlightDto flightDto);
    FlightDto updateFlight(Long id, FlightDto flightDto);
    FlightDto searchById(Long id);
    void deleteFlight(Long id);
    List<FlightDto> getAll();
}
