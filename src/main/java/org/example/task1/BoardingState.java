package org.example.task1;

public class BoardingState implements FlightState {
    @Override
    public void depart(Flight flight) {
        flight.log("Посадку завершено. Рейс вилетів.");
        flight.setState(new DepartedState());
    }

    @Override
    public void delay(Flight flight) {
        flight.log("Рейс затримано під час посадки.");
        flight.setState(new DelayedState(this));
    }

    @Override
    public void cancel(Flight flight) {
        flight.log("Рейс скасовано до вильоту.");
        flight.setState(new CanceledState());
    }
}