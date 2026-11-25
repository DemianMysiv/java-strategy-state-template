package org.example.task2;

public class PassengerFlightService extends FlightService {

    public PassengerFlightService(String flightNumber) {
        super(flightNumber);
    }

    @Override
    protected void unload() {
        log("Етап 2 [Вивантаження]: Подано трап, висадка пасажирів та розвантаження багажу.");
    }

    @Override
    protected void cleanCabin() {
        log("Додатковий етап [Прибирання]: Проведено стандартне прибирання пасажирського салону.");
    }

    @Override
    protected void load() {
        log("Етап 4 [Завантаження]: Посадка пасажирів та завантаження багажу.");
    }
}