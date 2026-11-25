package org.example.task2;

public class CargoFlightService extends FlightService {

    public CargoFlightService(String flightNumber) {
        super(flightNumber);
    }

    @Override
    protected void unload() {
        log("Етап 2 [Вивантаження]: Розвантаження вантажних контейнерів за допомогою навантажувачів.");
    }

    @Override
    protected void load() {
        log("Етап 4 [Завантаження]: Завантаження та надійне закріплення нових контейнерів.");
    }
}