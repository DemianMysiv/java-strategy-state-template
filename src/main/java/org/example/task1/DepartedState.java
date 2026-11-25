package org.example.task1;

public class DepartedState implements FlightState {
    @Override
    public void land(Flight flight) {
        flight.log("Рейс успішно приземлився.");
        flight.setState(new LandedState());
    }
}