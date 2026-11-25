package org.example.task2;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public abstract class FlightService {
    protected String flightNumber;

    public FlightService(String flightNumber) {
        this.flightNumber = flightNumber;
    }


    public final void serviceFlight() {
        log("Початок обслуговування рейсу.");
        acceptAircraft();
        unload();
        prepareForDeparture();
        cleanCabin();
        load();
        releaseAircraft();
        log("Обслуговування рейсу завершено.");
    }


    protected void acceptAircraft() {
        log("Етап 1 [Прийняти борт]: Літак прийнято на стоянку, встановлено колодки.");
    }

    protected void prepareForDeparture() {
        log("Етап 3 [Підготовка]: Заправка паливом та технічний огляд систем.");
    }

    protected void releaseAircraft() {
        log("Етап 5 [Випуск]: Дозвіл на руління отримано, борт випущено.");
    }


    protected abstract void unload();
    protected abstract void load();


    protected void cleanCabin() {
    }


    protected void log(String message) {
        if (message != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
            System.out.println("[" + time + "] [Обслуговування " + flightNumber + "] " + message);
        }
    }
}