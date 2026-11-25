package org.example.task1;

public class PlannedState implements FlightState {
    @Override
    public void openRegistration(Flight flight) {
        flight.log("Реєстрацію відкрито.");
        flight.setState(new RegistrationState());
    }

    @Override
    public void delay(Flight flight) {
        flight.log("Рейс затримано до початку реєстрації.");
        flight.setState(new DelayedState(this));
    }

    @Override
    public void cancel(Flight flight) {
        flight.log("Рейс скасовано заздалегідь.");
        flight.setState(new CanceledState());
    }
}