package org.example.task3;

public class FlightInfo {
    private final String flightNumber;
    private final String airline;
    private final double aircraftWeightTons;
    private final int passengerCount;

    public FlightInfo(String flightNumber, String airline, double aircraftWeightTons, int passengerCount) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.aircraftWeightTons = aircraftWeightTons;
        this.passengerCount = passengerCount;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public double getAircraftWeightTons() {
        return aircraftWeightTons;
    }

    public int getPassengerCount() {
        return passengerCount;
    }
}