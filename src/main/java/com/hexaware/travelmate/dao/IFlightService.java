
package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Flight;
import java.util.List;

public interface IFlightService {

    Flight getFlightById(int flightId);

    List<Flight> getAllFlights();

    void addFlight(Flight flight);

    void updateFlight(Flight flight);

    void deleteFlight(int flightId);

    boolean checkFlightAvailability(int flightId, int seats);

    void reserveFlight(int flightId, int seats);

    void releaseFlight(int flightId, int seats);
}
