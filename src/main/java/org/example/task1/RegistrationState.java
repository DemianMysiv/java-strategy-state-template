package org.example.task1;

public class RegistrationState implements FlightState {
    @Override
    public void registerPassenger(Flight flight) {
        flight.log("Пасажира успішно зареєстровано.");
    }

    @Override
    public void board(Flight flight) {
        flight.log("Реєстрацію закрито. Розпочинаємо посадку.");
        flight.setState(new BoardingState());
    }

    @Override
    public void delay(Flight flight) {
        flight.log("Рейс затримано під час реєстрації.");
        flight.setState(new DelayedState(this));
    }

    @Override
    public void cancel(Flight flight) {
        flight.log("Рейс скасовано під час реєстрації.");
        flight.setState(new CanceledState());
    }
}