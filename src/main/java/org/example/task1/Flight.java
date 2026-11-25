package org.example.task1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Flight {
    private FlightState state;
    private String flightNumber;

    public Flight(String flightNumber) {
        this.flightNumber = flightNumber;
        this.state = new PlannedState();
        log("Рейс створено. Стан: Заплановано");
    }

    public void setState(FlightState state) {
        this.state = state;
    }


    public void log(String message) {
        if (message != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
            System.out.println("[" + time + "] [Рейс " + flightNumber + "] " + message);
        }
    }

    public void openRegistration() { state.openRegistration(this); }
    public void registerPassenger() { state.registerPassenger(this); }
    public void board() { state.board(this); }
    public void depart() { state.depart(this); }
    public void land() { state.land(this); }
    public void delay() { state.delay(this); }
    public void resume() { state.resume(this); }
    public void cancel() { state.cancel(this); }
}