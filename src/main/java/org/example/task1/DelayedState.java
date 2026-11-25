package org.example.task1;

public class DelayedState implements FlightState {
    private FlightState previousState;

    public DelayedState(FlightState previousState) {
        this.previousState = previousState;
    }

    @Override
    public void resume(Flight flight) {
        flight.log("Затримку знято. Відновлюємо попередній процес.");
        flight.setState(previousState);
    }

    @Override
    public void cancel(Flight flight) {
        flight.log("Затриманий рейс було остаточно скасовано.");
        flight.setState(new CanceledState());
    }
}